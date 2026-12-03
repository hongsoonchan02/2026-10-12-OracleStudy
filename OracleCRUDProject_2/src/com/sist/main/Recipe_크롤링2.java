package com.sist.main;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import com.sist.dao.RecipeDAO;
import com.sist.vo.RecipeVO;

public class Recipe_크롤링2 {

    public void recipeAllData() {
        int threadCount = 5;
        int queueCapacity = 20; // 대기 큐 최대 크기 제한

        BlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<>(queueCapacity);
        RejectedExecutionHandler callerRuns = new ThreadPoolExecutor.CallerRunsPolicy();

        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                threadCount,
                threadCount,
                0L,
                TimeUnit.MILLISECONDS,
                workQueue,
                callerRuns
        );

         RecipeDAO dao = RecipeDAO.getInstance();

        try {
            for (int i = 1; i <= 6930; i++) {
                final int page = i;

                pool.submit(() -> {
                    try {
                        Document doc = Jsoup.connect(
                                "https://www.10000recipe.com/recipe/list.html?order=accuracy&page=" + page
                        )
                        .timeout(10000)
                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                        .get();

                        Elements title = doc.select("div.common_sp_caption div.common_sp_caption_tit");
                        Elements poster = doc.select("img[src*=/recipe/]");
                        Elements chef = doc.select("div.common_sp_caption_rv_name");
                        Elements link = doc.select("div.common_sp_thumb a.common_sp_link");

                        int size = Math.min(
                                Math.min(title.size(), poster.size()),
                                Math.min(chef.size(), link.size())
                        );

                        for (int j = 0; j < size; j++) {
                            RecipeVO vo = new RecipeVO();
                            vo.setTitle(title.get(j).text());
                            vo.setPoster(poster.get(j).attr("src"));
                            vo.setChef(chef.get(j).text());
                            vo.setLink(link.get(j).attr("href"));
                            System.out.println(
	                                "페이지:" + page
	                                + " / 제목:" + vo.getTitle()
	                            );

                            // DB 저장 시 커넥션/Statement 누수 주의
                             dao.recipeInsert(vo);
                        }

                        if (page % 50 == 0) {
                            System.out.println("진행 완료 페이지: " + page + " (수집 건수: " + size + ")");
                        }

                        // 과도한 요청 방지용 짧은 대기
                        Thread.sleep(100);

                    } catch (Exception e) {
                        System.out.println("페이지 " + page + " 크롤링 실패: " + e.getMessage());
                    }
                });
            }

            pool.shutdown();
            pool.awaitTermination(2, TimeUnit.HOURS);
            System.out.println("크롤링 종료!");

        } catch (Exception e) {
            System.out.println("크롤링 중 오류: " + e.getMessage());
            pool.shutdownNow();
        }
    }

    public static void main(String[] args) {
        Recipe_크롤링2 r = new Recipe_크롤링2();
        r.recipeAllData();
    }
}
