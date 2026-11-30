select id from weather w1 
where temperature>(
    select temperature from weather w2 
    where datediff(w1.recorddate,w2.recorddate)=1
);