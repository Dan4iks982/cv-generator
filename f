[1mdiff --git a/pom.xml b/pom.xml[m
[1mindex 79c7d60..5e5d8bb 100644[m
[1m--- a/pom.xml[m
[1m+++ b/pom.xml[m
[36m@@ -64,7 +64,11 @@[m
 			<artifactId>spring-boot-starter-webmvc-test</artifactId>[m
 			<scope>test</scope>[m
 		</dependency>[m
[31m-	</dependencies>[m
[32m+[m[32m        <dependency>[m
[32m+[m[32m            <groupId>org.springframework.boot</groupId>[m
[32m+[m[32m            <artifactId>spring-boot-starter-actuator</artifactId>[m
[32m+[m[32m        </dependency>[m
[32m+[m[32m    </dependencies>[m
 [m
 	<build>[m
 		<plugins>[m
[1mdiff --git a/src/main/java/com/cvgenerator/model/Education.java b/src/main/java/com/cvgenerator/model/Education.java[m
[1mindex 199d930..5c767bc 100644[m
[1m--- a/src/main/java/com/cvgenerator/model/Education.java[m
[1m+++ b/src/main/java/com/cvgenerator/model/Education.java[m
[36m@@ -11,6 +11,10 @@[m [mpublic class Education {[m
         this.year = year;[m
     }[m
 [m
[32m+[m[32m    public String getUniversityName() {return universityName;}[m
[32m+[m[32m    public String faculty() {return faculty;}[m
[32m+[m[32m    public String year() {return year;}[m
[32m+[m
     @Override[m
     public String toString() {[m
         String text = universityName + ", " + faculty + " (" + year + ")";[m
[1mdiff --git a/src/main/java/com/cvgenerator/model/Job.java b/src/main/java/com/cvgenerator/model/Job.java[m
[1mindex 15844db..aea347a 100644[m
[1m--- a/src/main/java/com/cvgenerator/model/Job.java[m
[1m+++ b/src/main/java/com/cvgenerator/model/Job.java[m
[36m@@ -10,6 +10,11 @@[m [mpublic class Job {[m
         this.position = position;[m
         this.time = time;[m
     }[m
[32m+[m
[32m+[m[32m    public String getName() {return name;}[m
[32m+[m[32m    public String getPosition() {return position;}[m
[32m+[m[32m    public String getTime() {return time;}[m
[32m+[m
     @Override[m
     public String toString() {[m
         String text = name + ", " + position + " (" + time+")";[m
