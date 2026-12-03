/*
    4장 정리
      = 내장 함수 = 리턴형이 있는 함수 => 사용자 정의도 가능
      = 단일행 함수
        문자 함수
          SUBSTR(문자열|컬럼, 시작 위치, 자를 문자 갯수)
                             -------- 자바 (0), 오라클 (1)
          INSTR(문자열|컬럼, 찾는 문자, 시작 인덱스, 몇번째 있는 문자)
                                     ----------
                                     1 : 앞에서
                                     -1 : 뒤에서
          RPAD(문자열, 출력 갯수, 대체문자)
             => 아이디 찾기 / 비밀번호 찾기
          LENGTH => 문자 갯수
        숫자 함수
          CEIL(실수) => 올림 함수 => 총 페이지
          ROUND(실수) => 반올림, TRUNC() : 버림, MOD(숫자1, 숫자2) 숫자1 % 숫자2
        날짜 함수
          SYSDATE : 시스템 시간
          MONTHS_BETWEEN(현재, 과거) => 기간의 개월 수
        변환 함수
          TO_CHAR(컬럼 '변환 패턴')
                       yyyy/mm/dd hh24:mi:ss
                       99,999,999
          TO_DATE(문자열, 'YY/MM/DD')
        기타 함수
          NVL(컬럼, 대체값) => 컬럼의 값이 null => 대체값
      = 집계 함수
          COUNT() : row의 갯수
          MAX() / SUM() / AVG()
      = 기타 : RANK() / DENSE_RANK()
    --------------------------------------------------------
      VIEW : 가상테이블 => 메모리에 저장이 안됨
             보안 / 재사용 / 소스 간결하게 만든다
             = 한개 이상의 테이블을 참조 => 가상으로 만든 테이블
             = 테이블 같이 사용이 가능
             = 단순뷰 / 복합뷰 / 인라인뷰
                                | 테이블 대신 사용
                        | 3개 이상의 테이블 참조 => JOIN / SUBQUERY / GROUP BY
               ----- 1개 테이블 참조
               형식
                 CREATE OR REPLACE VIEW view_name
                 AS
                   SELECT ~~
                 => 저장이 SELECT ~~문장이 저장
                 => SELECT text
                    FROM user_views
                    WHERE view_name = '대문자 View 이름'
                 SELECT ~
                 FROM (SELECT ~~) => 일회성 / 보안
       SEQUENCE : 자동 증가번호
              형식)
                   CREATE SEQUENCE seq이름
                   START WITH 1
                   INCREMENT BY 1
                   NOCACHE
                   NOCYCLE
        INDEX : 검색시 속도 향상
                = 검색시에 많이 사용되는 컬럼을 인덱스화
                = JOIN에 사용되는 컬럼
                = NULL값이 있는 컬럼이 있는 경우
                = 대용량 데이터가 있는 경우 적용하는 것이 좋다
                = INSERT / UPDATE / DELETE가 많은 테이블에서는 불리
                = 형식)
                  일반 인덱스 (B-Tree)
                   CREATE INDEX index명 ON 테이블(컬럼)
                  함수 기반
                   CREATE INDEX index명 ON 테이블(함수(컬럼)
                  복합 인덱스
                   CREATE INDEX index명 ON 테이블(컬럼, 컬럼)
                  UNIQUE 인덱스
                   CREATE UNIQUE INDEX index명 ON 테이블(컬럼)
                
                *** UNIQUE / PRIMARY 설정 => 자동 인덱스가 만들어진다
                *** 정렬
                    / *+ INDEX_ASC(테이블 인덱스명) * / 힌트 처리
                    INDEX_DESC(테이블 인덱스명)
*/

-- 검색
CREATE INDEX idx_recipe_title ON recipe(title);
CREATE INDEX idx_recipe_chef ON recipe(chef);

CREATE INDEX idx_food_name ON food(name);
CREATE INDEX idx_food_type ON food(type);

DESC recipe;

SELECT count(*)
FROM food;