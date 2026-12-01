CREATE TABLE board(
   no ,
   name ,
   subject ,
   content ,
   pwd , 
   regdate , 
   hit 
);
*/
-- 데이터형 / 제약조건 => 논리적설계 
CREATE TABLE board(
   no NUMBER,
   name VARCHAR2(51),
   subject VARCHAR2(4000),
   content CLOB,
   pwd VARCHAR2(10), 
   regdate DATE DEFAULT SYSDATE, 
   hit NUMBER DEFAULT 0
);
-- 데이터 추가 
INSERT INTO board(no,name,subject,content,pwd) 
VALUES(1,'홍길동','오라클 CRUD','오라클 CRUD','1234');
-- 전체를 지정하면 => DEFAULT가 적용이 안된다 
INSERT INTO board VALUES(2,'심청이','오라클 CRUD','오라클 CRUD',
'1234',SYSDATE,0);

-- 데이터 수정 
UPDATE board SET
subject='오라클 자바 연동을 위한 CRUD',
content='오라클 자바 연동을 위한 CRUD',
hit=1
WHERE no=1;
-- 게시판 + 댓글 : JOIN 
SELECT * FROM board;

-- 삭제 
DELETE FROM board 
WHERE no IN(1,2);

COMMIT;
/*
    DDL : column단위  => commit (자동) 복구가 어렵다 
          DBA,아키텍쳐 
    DML : row단위 => commit 저장 => 필요시에는 복구가 가능 
          웹 개발자 
*/
SELECT CEIL(COUNT(*)/10) FROM board;

INSERT INTO board(no,name,subject,content,pwd) 
VALUES((SELECT NVL(MAX(no)+1,1) FROM board),'홍길동',
'오라클 CRUD','오라클 CRUD','1234');
commit;