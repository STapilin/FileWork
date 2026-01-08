package org.example;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Action {

        public static void showCatalog(File path) {
            if (path != null) {
                System.out.println("Содержимое каталога " + path.toString().toUpperCase());
                List<String> catalog = new ArrayList<>();

                for (File str : path.listFiles()) {
                    if (str.isDirectory()) {
                        catalog.add(" |-- " + str.getName().toUpperCase());
                    } else {
                        catalog.add(str.getName().toLowerCase());
                    }
                }
                catalog.stream().sorted().forEach(cat -> System.out.println(cat));
            } else {
                System.out.println("Каталог не выбран");
            }
        }

        public static File isFileExist (File path, String fileName) {
            File file = null;

            if (fileName.contains("/")) {
                if (new File(fileName).isFile()) {
                    file = new File(fileName);
                    System.out.println("Выбран рабочий файл " + file.getName());
                } else {
                    file = null;
                    System.out.println("Файл не указан или не существует! ");
                }
            } else {
                if (path != null) {
                    file = new File(path, fileName);
                } else {
                    file = null;
                    System.out.println("Файл не существует в рабочем каталоге либо каталог не задан");
                }
            }
            return file;
        }

        public static void showFile (File file) {
            if (file == null) {
                System.out.println("Файл не выбран");
                return;
            }

            try(FileReader reader = new FileReader(file)) {
                System.out.println("\nСодержимое файла " + file + ":");
                int count;
                while((count=reader.read())!=-1){
                   System.out.print((char)count);
                }
            } catch(IOException ex){
                System.out.println(ex.getMessage());
            }
            System.out.println("\n");
        }


        public static void showPropFile (File file) {
            if (file == null) {
                System.out.println("Файл не выбран");
                return;
            }

            if (file.isFile()) {
                System.out.println("Файл: " + file.getName());
                System.out.println("Расположен: " + file.getParent());
                System.out.println("Размер: " + file.length());
                System.out.println("Скрытность: " + (file.isHidden() ? "Да" : "Нет"));
                SimpleDateFormat sdf = new SimpleDateFormat("dd.mm.yyyy HH:mm:ss");
                String modified = sdf.format(new Date(file.lastModified()));
                System.out.println("Изменен: " + modified);
            }else {
                System.out.println("Файл или путь к файлу не существует");
            }
        }

}
