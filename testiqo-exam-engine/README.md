# testiqo-exam-engine

## Note

- When a directory is empty, Git will not accept it by default because there are no files or subdirectories to commit changes.so to commit the directory we have added .gitkeep file in directory
- When we use this directory first Please remove .gitkeep file from the directory.
- Please don't commit your local db password in application.yml file. 
- Please follow below naming convention when you create new sql file. 
  - **VERSION__NAME.sql**
    - Here, **VERSION** refers to the version number of the migration, and **NAME** is a combination of your **task number** and **date** when you committed the file
      - e.g **V1__TQB_11_1_5_2023**
        - TQB_11 : task number
        - 1_5_2023 : date in a format of dd_mm_YYYY
- When we start the server make sure to create folder structure for logger like this **/var/testiqo/logs/exam-engine** in same location when you have pull your project.
 - If you are using windows
   - When we create build make sure to change the value of logback property for like this : **{Absolute Path}/var/testiqo/logs/exam-engine**
- Before creating any pull request we must format the code using spotless. Execute below commands to format the code base.
  - `./gradlew spotlessApply`
- Please follow this steps to create testiqo-exam-engine jar
  - Execute this command to build your project
    - `./gradlew clean check build`
    - Check the jar file in this directory :- testiqo-exam-engine\exam-engine-core\build\libs
- Please follow this steps to run testiqo-exam-engine jar
  - execute this command to run the jar file
    - Go to Directory : cd .\exam-engine-core\build\libs\
      - run jar file : **java -jar exam-engine-core.jar**