/*
    4장
        = 내장함수
        = 서브쿼리
            = 스칼라 서브쿼리
            = 인라인뷰
        = 뷰(View) : 복잡한 쿼리문장이 있는 경우 => 단순화
                     보안이 필요한 경우
                     => 데이터를 저장하지 않고 SELECT문장 저장
                     => 필요시에 재사용
        = 인덱스(Index) : 검색의 최적화 
        
        서브쿼리
            = SQL내부에 포함된 SELECT 문장
            = 사용 목적 : 다른 SQL의 실행 결과를 조건이나 데이터로 활용
                         재 필터링
            = 서브쿼리는 ()안 존재
            = CREATE / VIEW / INSERT / UPDATE / DELETE / SELECT
              사용이 가능
              # JOIN은 SELECT문장에서 가능
            = 종류
                1) 단일행 서브쿼리 : 하나의 행만 변환
                   => 비교 대상이 한개의 값일 때 사용
                   => WHERE 컬럼 연산자 (서브쿼리)
                2) 다중행 서브쿼리 : 여러행을 변환
                   => 비교 대상이 여러개인 경우 사용
                   => IN, EXISTS, ANY, ALL, SOME
                3) 다중 컬럼 서브쿼리 : 여러 컬럼을 동시에 비교
                   => 두개 이상의 조건을 묶어서 비교
                4) 스칼라 서브쿼리
                   => 컬럼을 대신 사용
                   => 복잡한 JOIN이 있는 경우
                   => SELECT뒤에
                5) 인라인뷰
                   => 테이블 대신 사용
                   => Top-N : 인기순위, Hit, ViewCount가 많은 순 ...
                   => rownum : 가상 컬럼을 동원
*/

-- 다중 컬럼 서브쿼리
-- 1. 부서별 최고급여를 받는 사원 조회
SELECT ename, deptno, sal
FROM emp
WHERE (deptno, sal) IN(
    SELECT deptno, MAX(sal)
    FROM emp
    GROUP BY deptno
);

-- 2. 직급별 최고 급여를 받는 사원 조회
SELECT ename, job, sal
FROM emp
WHERE (job, sal) IN(
    SELECT job, MAX(sal)
    FROM emp
    GROUP BY job
);

-- 각부서에서 가장 먼저 입사한 사원 조회
SELECT ename, deptno, hiredate
FROM emp
WHERE (deptno, hiredate) IN(
    SELECT deptno, MIN(hiredate)
    FROM emp
    GROUP BY deptno
);
/*
    WHERE (column1, column2) IN(
        SELECT column1, column2
        FROM 테이블명
    );
    => 각 부서별, 각 직급별, 입사년도별
        deptno     job     hiredate => GROUP BY
*/

-- 스칼라 서브쿼리 : 다른 테이블에 있는 데이터를 동시에 조회
-- JOIN대신 사용하는 경향이 있다
-- 단점은 SQL문장이 길어진다
-- JOIN보다 속도가 빠르다
-- 집계합수 + 단일 컬럼을 조회 할 수 있다  
SELECT ename, (SELECT dname FROM dept
               WHERE emp.deptno = dept.deptno) as dname
FROM emp;

-- 사원별 급여 / 전체 평균 급여
SELECT ename, sal, (SELECT ROUND(AVG(sal))
                    FROM emp) as avg
FROM emp;

-- 인라인뷰
-- FROM (SELECT ~)
-- 테이블처럼 사용
-- 부서별, 상품별 => 상위 랭크
-- 임시 테이블로 사용 => 보안
SELECT ename, job, hiredate
FROM (SELECT empno, ename, job, sal, deptno FROM emp);

-- 부서별 평균 급여가 5000000이상 사원 조회
SELECT deptno, avg_sal
FROM (SELECT deptno, ROUND(AVG(sal)) as avg_sal
      FROM emp
      GROUP BY deptno)
WHERE avg_sal >= 5000000;

-- 급여가 높은 상위 5명
SELECT *
FROM (SELECT ename, sal FROM emp ORDER BY sal DESC)
WHERE rownum <= 5;

/*
    SUBSTR() / INSTR() / LENGTH()
    CEIL() / ROUND()
    TO_CHAR() / EXTRACT()
    NVL()
    SYSDATE
*/
























