-- Все поля для пользователей старше 27 лет, сортировка по возрасту по убыванию
SELECT *
FROM PERSONS
WHERE age > 27
ORDER BY age DESC;
