package org.example;

import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.example.Action.isFileExist;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String def;
        Integer command;
        String fileName = "не задан";
        File file = null, path = null;


        while (true) {
            System.out.println("\nСейчас в работе \tкаталог: " + ((path != null) ? path.toString().toUpperCase() : "не выбран") + "\t файл: " + ((file != null) ? file.getName() : " не выбран"));
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("|  1 выбрать каталог | 2 показать рабочий каталог | 3 выбрать файл | 4 открыть файл | 5 свойства файла | 6 переписать файл | 0 выход |");
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");

            if (scan.hasNextInt()) {
                command = scan.nextInt();
            } else {
                command = -1;
            }

            switch (command) {
                case 0 -> {
                    System.out.println("Всего хорошего!");
                    System.exit(0);
                }

                case 1 -> {
                    def = scan.nextLine();
                    System.out.print("Введите путь к файлу или Enter для выхода в меню ");
                    path = new File(scan.nextLine());

                    if (path.isDirectory()) {
                        System.out.println("Выбран рабочий каталог " + path.toString().toUpperCase());
                    } else {
                        System.out.println("Каталог \" " + path.toString().toUpperCase() + " \" не существует! ");
                        path = null;
                        file = null;
                    }
                }

                case 2 -> {
                    Action.showCatalog(path);
                }

                case 3 -> {
                    def = scan.nextLine();
                    System.out.print("Введите путь и название файла или название файла в рабочем каталоге ");
                    fileName = scan.nextLine();

                    file = isFileExist(path, fileName);
                    if (file != null) {
                        path = new File(file.getParent());
                        System.out.println("Выбран рабочий каталог " + path.toString().toUpperCase());

                       if (!file.isFile()) {
                            file = new File(path, fileName);
                           try {
                               if (!file.exists()) {
                                   System.out.println("\nФайл с именем " + file + " в каталоге " + path.toString().toUpperCase() + " не существует! " +
                                           "\nСоздать файл? " + file + "в каталоге " + path.toString().toUpperCase() + "\n1 - да, 0 - нет");
                                   if (scan.hasNextInt() && scan.nextInt() == 1) {
                                       file.createNewFile();
                                       System.out.println("Создан файл " + file + " в рабочем каталоге " + path.toString().toUpperCase());

                                   } else {
                                       file = null;
                                   }
                               }
                           } catch (IOException ex) {
                               System.out.println(ex.getMessage());
                           }
                       }
                    }
                }

                case 4 -> {
                    Action.showFile(file);
                }

                case 5 -> {
                    Action.showPropFile(file);
                }

               case 6 -> {
                    boolean appmode = false;

                    if ( file != null && file.exists()) {
                        System.out.println("Дописать - 1, перезаписать - 0");
                        if (scan.hasNextInt() && scan.nextInt() == 1) {
                            appmode = true;
                        }
                        def = scan.nextLine();
                    } else {
                        System.out.println("Рабочий файл не выбран");
                        continue;
                    }

                    System.out.println("Наберите текст. После набора текста введите текст F2");
                    List <String> content = new ArrayList<>();
                    String line = "";

                    while (true) {
                        line = scan.nextLine();
                        if (line.equals("F2")) {
                            break;
                        }
                        content.add(line);
                    }

                    System.out.println("Выполняю ");

                    try(FileWriter writer = new FileWriter(file, appmode))
                    {
                        for (String ln : content) {
                            writer.append(ln + "\n");
                        }
                    }
                    catch(IOException ex){
                        System.out.println(ex.getMessage());
                    }
                        System.out.println("Файл " + fileName + " перезаписан");
                }


                default -> {
                    System.out.println("Неверная команда");
                    def = scan.nextLine();
                }
            }
        }
    }
}