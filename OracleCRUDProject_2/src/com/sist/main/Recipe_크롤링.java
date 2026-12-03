package com.sist.main;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import com.sist.dao.RecipeDAO;
import com.sist.vo.RecipeVO;

public class Recipe_크롤링 {

	RecipeDAO dao = RecipeDAO.getInstance();

	public void recipeAllData()
	{
	    // 동시에 실행할 스레드 개수
	    int threadCount = 5;
	
	    // ThreadPool 생성
	    ExecutorService pool =
	            Executors.newFixedThreadPool(threadCount);
	
	    //RecipeDAO dao = RecipeDAO.newInstance();
	
	    try
	    {
	        for(int i = 1; i <= 6968; i++)
	        {
	            final int page = i;
	
	            // 작업을 스레드풀에 등록
	            pool.submit(() -> {
	
	                try
	                {
	                    Document doc = Jsoup.connect(
	                        "http://www.10000recipe.com/recipe/list.html?order=accuracy&page="
	                        + page
	                    )
	                    .timeout(10000)
	                    .userAgent("Mozilla/5.0")
	                    .get();
	
	                    Elements title = doc.select(
	                        "div.common_sp_caption div.common_sp_caption_tit"
	                    );
	
	                    Elements poster = doc.select(
	                        "img[src*=/recipe/]"
	                    );
	
	                    Elements chef = doc.select(
	                        "div.common_sp_caption_rv_name"
	                    );
	
	                    Elements link = doc.select(
	                        "div.common_sp_thumb a.common_sp_link"
	                    );
	
	                    // 요소 개수 중 가장 작은 값 사용
	                    int size = Math.min(
	                        Math.min(title.size(), poster.size()),
	                        Math.min(chef.size(), link.size())
	                    );
	
	                    for(int j = 0; j < size; j++)
	                    {
	                        try
	                        {
	                            RecipeVO vo = new RecipeVO();
	
	                            vo.setTitle(title.get(j).text());
	                            vo.setPoster(poster.get(j).attr("src"));
	                            vo.setChef(chef.get(j).text());
	                            vo.setLink(link.get(j).attr("href"));
	
	                            System.out.println(
	                                "페이지:" + page
	                                + " / 제목:" + vo.getTitle()
	                            );
	
	                            // DB 저장
	                             dao.recipeInsert(vo);
	
	                        }
	                        catch(Exception e)
	                        {
	                            e.printStackTrace();
	                        }
	                    }
	
	                }
	                catch(Exception e)
	                {
	                    System.out.println(
	                        "페이지 " + page + " 크롤링 실패"
	                    );
	                    e.printStackTrace();
	                }
	
	            });
	        }
	
	        // 새로운 작업 등록 중지
	        pool.shutdown();
	
	        // 모든 작업 완료 대기
	        pool.awaitTermination(1, TimeUnit.HOURS);
	
	        System.out.println("크롤링 종료!");
	
	    }
	    catch(Exception e)
	    {
	        e.printStackTrace();
	        pool.shutdownNow();
	    }
	  }
	  public static void main(String[] args) {
		   Recipe_크롤링 r=new Recipe_크롤링();
		   r.recipeAllData();
	  }

}
