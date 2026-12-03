/*
    1. 뷰 생성
        = CREATE VIEW를 생성할 수 있는 권한 부여
          conn SYSTEM / happy, SYSDBA => 관리자 계정
          conn hr/happy => 사용자 계정
          => GRANT CREATE VIEW TO 계정 => 권한 부여
          => REVOKE CREATE VIEW FROM 계정 => 권한 해제
*/

-- 1. 테이블 복사
CREATE TABLE emp_copy
AS
    SELECT * FROM emp;
    
SELECT * FROM emp_copy; -- emp_copy를 참조 => 가상 테이블 (VIEW)

CREATE TABLE dept_copy
AS
    SELECT * FROM dept;
    
SELECT *
FROM dept_copy;

-- VIEW를 생성하면 일반 테이블과 동일하게 사용이 가능
-- 2. 뷰 생성 => 단순뷰
CREATE VIEW v_emp
AS 
  SELECT * FROM emp_copy;
  
-- 3. 확인
SELECT *
FROM v_emp;

-- 4. 데이터 추가
INSERT INTO v_emp
VALUES(2000, '홍길동', '대리', '26/12/01', 30000, 3500000, 10);
COMMIT;

-- 5. 데이터를 수정
UPDATE v_emp SET
job = '사원', deptno = 20
WHERE empno = 2000;

-- 6. 삭제
DELETE FROM v_emp
WHERE empno = 2000;

COMMIT;

SELECT * FROM emp_copy;
-- 테이블 한개만 참조시에 DML이 가능

-- VIEW 삭제
DROP VIEW v_emp; -- table과는 관계없이 View만 삭제

CREATE VIEW v_emp
AS
  SELECT * FROM emp_copy WITH READ ONLY; -- DML은 사용이 불가능 => 읽기만 가능

/*
INSERT INTO v_emp
VALUES(2000, '홍길동', '대리', '26/12/01', 30000, 3500000, 10);
*/

-- 원래 기능 SELECT를 이용해서 검색만 가능하게 => WITH READ ONLY
-- WITH CHECK OPTION => DML 가능 => Default

-- 7. 실제 View에 저장된 데이터 확인
SELECT text
FROM user_views
WHERE view_name = 'V_EMP';
-- 단점이 수정을 못한다
-- VIEW 수정
DROP VIEW v_emp;
-- CREATE : 생성
-- CREATE OR REPLACE : 없는 경우 생성, 있는 경우에는 덮어쓴다
CREATE OR REPLACE VIEW v_emp
AS
 SELECT empno, ename, sal, hiredate, job, deptno, comm FROM emp_copy;
 
-- SQL문장이 복잡 => 자주 사용
-- 복합 뷰 : 여러개 테이블을 연결할때 사용 => SQL문장 저장

/*
    구분          단순뷰         복합뷰         인라인뷰
    기반      테이블 1개 참조      2개이상, 집계 서브쿼리
                                재사용         일회성
   JOIN            X              O             O
   GROUP BY        X              O             O 
   함수           제한적            O             O
   용도      : 특정 컬럼 조회        여러 테이블 통합
   ----------------------------------------------------
*/
-- 1. 단순뷰 => 사원 이름 / 급여만 조회
CREATE OR REPLACE VIEW v_emp01
AS
 SELECT ename, sal
 FROM emp_copy;
 
SELECT *
FROM v_emp01;

-- 2. 급여가 5000000이상
CREATE OR REPLACE VIEW v_emp02
AS
 SELECT * FROM emp_copy
 WHERE sal >= 5000000;
 
SELECT *
FROM v_emp02;

-- 쇼핑몰 => 등급별 저장을 따로 하는 경우 : VIP만 저장
-- 사원의 실적 분기별 저장 => 인센티브
-- 카페 / 블로그
-- 10번 부서에서 근무하는 사원만 저장

CREATE OR REPLACE VIEW v_emp03
AS
    SELECT * FROM emp_copy
    WHERE deptno = 10;
    
SELECT *
FROM v_emp03;

-- 사원이름 급여를 별칭으로 저장
CREATE OR REPLACE VIEW v_emp04
AS
    SELECT ename "이름", sal "급여"
    FROM emp_copy;
    
SELECT *
FROM v_emp04;

DROP VIEW v_emp04;
DROP VIEW v_emp03;
DROP VIEW v_emp02;
DROP VIEW v_emp01;

-- 복합뷰 : 두개 이상의 테이블의 데이터를 연결해서 SQL => 저장
-- 복잡한 SQL => 간결하게 SQL문장을 만든다
-- emp_copy, salgrade, dept_copy => 통합해서 저장
CREATE OR REPLACE VIEW emp_total
AS
    SELECT empno, ename, job, hiredate, sal, comm, emp_copy.deptno, dname, loc, grade
    FROM emp_copy JOIN dept_copy
    ON emp_copy.deptno = dept_copy.deptno
    JOIN salgrade
    ON sal BETWEEN losal AND hisal WITH READ ONLY;
    
SELECT * FROM emp_total;
DESC emp_total;

-- 부서별 사원수
CREATE OR REPLACE VIEW emp_total01
AS
    SELECT deptno, COUNT(*) AS cnt
    FROM emp
    GROUP BY deptno;
    
SELECT *
FROM emp_total01;

-- 부서별 평균 급여 => 일반 웹 개발자 = 관리자 페이지
CREATE OR REPLACE VIEW emp_total02
AS
    SELECT deptno, ROUND(AVG(sal)) as avg
    FROM emp_copy
    GROUP BY deptno;
    
SELECT *
FROM emp_total02;

SELECT *
FROM user_views
WHERE view_name LIKE 'EMP%';

SELECT *
FROM user_tables; 

-- 인라인 뷰 : 임시 저장 => 재사용이 불가능
-- FROM뒤에 테이블을 대체 => 페이지 / GROUP BY ...
-- CREATE VIEW / CREATE OR REPLACE로는 생성이 안된다
-- 일회성
-- TOP-N 상위, 인기순위, 조회수
-- 급여 상위 3명 추출
SELECT *
FROM (SELECT *
      FROM emp
      ORDER BY sal DESC)
WHERE rownum <= 3;

-- 부서별 평균 급여 조회
SELECT dname, 평균급여
FROM dept d, (SELECT deptno, ROUND(AVG(sal)) as 평균급여
              FROM emp
              GROUP BY deptno) a
WHERE d.deptno = a.deptno;

-- 부서별 사원수 조회
SELECT dname, 사원수
FROM dept d
JOIN (SELECT deptno, COUNT(*) AS 사원수
      FROM emp
      GROUP BY deptno) a
ON d.deptno = a.deptno;

-- TOP-N
-- View 조회 => user_views
/*
    CREATE VIEW / CREATE OR REPLACE VIEW => user_view;
        => 오라클 자체 테이블에 저장
    => FROM (SELECT~) -> 확인이 안됨 => 일회성
        => SQL 내부에 작성
    => 인기 레시피 / 인기 맛집 ....
    
    단순뷰 : 한개의 테이블 기반 => 특정 컬럼이나 행만 조회
    복합뷰 : JOIN, GROUP BY, SUBQUERY => 여러개 테이블 통합
    인라인 뷰 : FROM절 서브쿼리 = 임시 테이블
    
    VIEW 수정, 삭제
        CREATE OR REPLACE VIEW, DROP VIEW
    VIEW 데이터 변경 : INSERT / UPDATE / DELETE
    옵션
        WITH CHECK OPTION : DML이 가능
        WITH READ ONLY : 읽기 전용
    VIEW 제약사항 => 복합뷰는 DML에 제한
    VIEW 중첩 = VIEW 기반 => 다른 VIEW 생성
    데이터 딕셔너리
        => user_views / all_views / dba_views
           ----------
    rownum : 오라클에 지원하는 가상 컬럼
             실행시에 자동으로 => row의 번호를 부여 (1번부터)
             => rownum 변경 => 인라인 뷰를 이용해서 변경 가능
             rownum의 단점은 중간 데이터 처리가 불가능
    
*/



















