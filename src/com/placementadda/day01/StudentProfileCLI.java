package com.placementadda.day01;

public class StudentProfileCLI {
    public static void main(String[] args) {
          byte batchno =1;
          short gradyear = 2028;
          int rollid = 1083;
          long mobile = 8109844646l;
          float cgpa = 6.8f;
          double targetsalaryLpa = 7.0;
          char section = 'A';
          boolean active = true;

          var fullname = " kartik jangde";
        System.out.println("=========== student profile ===========");
        System.out.println("name" + fullname);
        System.out.println("batch no"+ batchno);
        System.out.println("grad year"+ gradyear);
        System.out.println("roll id"+ rollid);
        System.out.println("mobile"+ mobile);
        System.out.println("cgpa"+ cgpa);
        System.out.println("target salary lpa"+ targetsalaryLpa);
        System.out.println("section" + section);
        System.out.println("active "+ active);
    }
}
