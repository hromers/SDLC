# Идеальное похудение

Учебный калькулятор тренировочного пульса, вариант 17. Автор: Лапко М. А., группа 450504, БГУИР.

Java Swing, MVC с активной моделью. К базовым 50 % и 70 % резерва пульса прибавляется поправка по тренажёру от 0 до 3 процентных пунктов. После расчёта принятый результат можно скопировать в буфер обмена. Программа не является медицинской рекомендацией.

## Запуск

Нужны JDK 21 и графическая среда ОС. Из корня репозитория:

```sh
javac -encoding UTF-8 -d out src/main/java/*.java
java -cp out Main
```

Сторонние библиотеки не используются. Последние принятые параметры хранятся только в памяти до закрытия приложения.

## Материалы ЛР3

- [Спецификация требований SRS](srs/srs-template.md).
- [Модель SysMLv2](models/fatloss.sysml).
- [Мокап](images/ui-mockup.png) и [редактируемый SVG](images/ui-mockup.svg).
- [Исходник мокапа Excalidraw](images/ui-mockup.excalidraw) и [исходник состояний](images/ui-states.excalidraw).
- [Состояния интерфейса](images/ui-states.png).
- [Графическое представление модели](images/sysml-requirements.png).
- Реальные снимки: [начальное окно](images/app-start.png), [форма](images/app-input.png), [результат](images/app-result.png).
- [Теория для защиты](docs/lab3-defense.md).

Исходники приложения находятся в `src/main/java`. Граница между базовыми требованиями ЛР3 и изменениями учебной реализации описана в SRS, раздел 7.

## Материалы ЛР4

- [SDD и семь проектных представлений](sdd/sdd-template.md).
- ADR: [Swing и MVC](adr/0001-swing-mvc.md), [память сеанса](adr/0002-session-state.md), [события модели](adr/0003-model-events.md), [проект копирования](adr/0004-clipboard.md).
- [План и расчет ресурсов](plan/plan.md), [сценарий двух раундов](plan/negotiations.md).
- [Проект изменений SRS](srs/lab4-changes.md), [теория для защиты](docs/lab4-defense.md).

Документы различают существующий код и предложенные функции. Учебный сценарий не является свидетельством переговоров с реальным заказчиком.

## Диаграммы ЛР5

| Диаграмма | Просмотр | Для сдачи | Исходник |
| --- | --- | --- | --- |
| Прецедентов | [SVG](docs/design/uml/use-cases.svg) | [PDF](docs/design/uml/use-cases.pdf) | [PlantUML](docs/design/uml/use-cases.puml) |
| Активности | [SVG](docs/design/uml/activity.svg) | [PDF](docs/design/uml/activity.pdf) | [PlantUML](docs/design/uml/activity.puml) |
| Состояний | [SVG](docs/design/uml/states.svg) | [PDF](docs/design/uml/states.pdf) | [PlantUML](docs/design/uml/states.puml) |
| Последовательности | [SVG](docs/design/uml/sequence.svg) | [PDF](docs/design/uml/sequence.pdf) | [PlantUML](docs/design/uml/sequence.puml) |

## ЛР6 — статическая структура системы

[Отчёт DOCX](docs/lab6/ЛР6.docx) · [Отчёт PDF](docs/lab6/ЛР6.pdf) · [SDD](sdd/sdd-template.md) · [ADR-0006](adr/0006-static-structure.md)

SVG содержит редактируемый макет с ручным размещением блоков и линий; из него подготовлены отдельные листы PDF и рисунки в отчёте. PlantUML описывает те же элементы и связи с автоматической компоновкой.

| Диаграмма | Просмотр | Для сдачи | Исходник |
|---|---|---|---|
| Классов | [SVG](docs/design/uml/classes.svg) | [PDF](docs/design/uml/classes.pdf) | [PlantUML](docs/design/uml/classes.puml) |
| Компонентов | [SVG](docs/design/uml/components.svg) | [PDF](docs/design/uml/components.pdf) | [PlantUML](docs/design/uml/components.puml) |
| Развёртывания | [SVG](docs/design/uml/deployment.svg) | [PDF](docs/design/uml/deployment.pdf) | [PlantUML](docs/design/uml/deployment.puml) |

Для демонстрации F10 запустите приложение, введите 30 лет, 60 уд/мин и выберите велотренажёр. После расчёта нажмите «Копировать результат» и вставьте текст: границы — 125 и 151 уд/мин. Измените поля и отмените ввод: для копирования останется прежний результат.
