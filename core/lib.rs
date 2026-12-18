fn near(d:f64,c:f64)->bool {
    d.is_finite() && c.is_finite() && d>0. && c>0. &&
    (c/d/std::f64::consts::PI-1.).abs() <= 0.050000000001
}
#[no_mangle]
pub extern "C" fn grade(a:f64,b:f64,c:f64,d:f64,reason:i32,e:f64,f:f64)->i32 {
    let measured = near(a,b) && near(c,d);
    let score=40*measured as i32 + 40*(reason==1) as i32 + 20*near(e,f) as i32;
    if measured && reason==1 {score} else {-score}
}
#[test]fn rubric(){
 assert_eq!(grade(10.,31.,20.,63.,1,30.,94.),100);
 assert_eq!(grade(10.,31.,20.,63.,1,30.,11.),80);
 assert_eq!(grade(10.,31.,20.,63.,0,30.,94.),-60);
 for x in [0.,f64::NAN,-1.,f64::INFINITY,40.] {assert!(grade(10.,x,20.,63.,1,30.,94.)<0);}
}
