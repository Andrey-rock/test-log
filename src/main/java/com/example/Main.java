package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Приложение запущено45");
        logger.debug("Отладочное сообщение46");
        logger.error("Пример ошибки47", new Exception("Тестовая ошибка48"));

        try {
            // Ваш код
            logger.info("Операция выполнена успешно49");
        } catch (Exception e) {
            logger.error("Ошибка при выполнении операции411", e);
        }
    }
}