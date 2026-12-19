# Лаб 15: Git workflow, PR review ба CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026)

- Овог нэр: Б. Аззаяа
- Оюутны код: B242270803
- GitHub хэрэглэгч: Azzaya0918
- Репо: https://github.com/Azzaya0918/lab15-sqat
- Хамтрагч: байхгүй. Ганцаарчилсан хувилбараар хийсэн (Required approvals = 0), өөрийн PR-ыг өөрөө шалгаж, нэмэлтээр AI туслахаар review хийлгэсэн.

## Орчин
- Java
```openjdk version "17.0.20.1" 2026-08-18
OpenJDK Runtime Environment (build 17.0.20.1+1-1-26.04-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.20.1+1-1-26.04-Ubuntu, mixed mode, sharing)
```
- mvn
```Apache Maven 3.9.12
Maven home: /usr/share/maven
Java version: 17.0.20.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.33.2-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## Хэсэг 1: Репо ба хамгаалагдсан main

`main` branch дээр ruleset (Enforcement: Active) тохируулсан:

- Require a pull request before merging (Required approvals: 0, хамтрагчгүй тул)
- Require status checks to pass: `build`
- Require branches to be up to date
- Block force pushes
- Bypass list хоосон

Шууд push-ийн шалгалт:

- Анх ruleset идэвхжээгүй (Active биш) байсан тул туршилтын push амжилттай болсон. Үүнээс `test: direct push to main` нэртэй 2 commit main дээр үлдсэн (8365a60, ba7ab50).
- Ruleset-ийг Active болгож зассаны дараа дахин туршиход GitHub татгалзсан (results/direct-push-rejected.txt):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

- Force push хориотой тул тэр 2 commit-ийг PR #1 дотор `git revert`-ээр цэвэрлэсэн.

## Хэсэг 2-3: PR #1, multiply ба divide

PR #1: https://github.com/Azzaya0918/lab15-sqat/pull/1

Calculator-д `multiply`, `divide` (b == 0 үед IllegalArgumentException) нэмж, CalculatorTest-д тест нэмсэн (assertThrows орсон). Эцсийн локал build: `Tests run: 13, Failures: 0, Errors: 0`, `BUILD SUCCESS` (results/mvn-verify-pr1.txt). Ногоон CI-тай Squash and merge хийсэн (f6db0d3).

Review: хамтрагчгүй тул PR-ыг 1 цагийн дараа "өөр хүний нүдээр" checklist-ийн дагуу шалгаж, мөр дээр нь 3 inline сэтгэгдэл бичсэн. Нэмээд AI туслахаар 6 чиглэлээр review хийлгэж, олдвор бүрийн шийдвэрийг review-ai.md-д баримтжуулсан (6 олдвороос 2 нь худал дохио).

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| divide(Integer.MIN_VALUE, -1) overflow болж алдаа шидэхгүй | Зөв байдал | Няцаасан: Java-ийн int-ийн ердийн зан төлөв, лабын шаардлагад overflow-ийн заалт алга, Math.divideExact руу шилжих нь API-ийн зан төлөвийг өөрчилнө тул дараа нь тусдаа PR-аар авч үзнэ |
| divideByZeroThrows зөвхөн алдааны төрлийг шалгаж, мессежийг шалгадаггүй | Тестүүд | Зассан: ex.getMessage()-ийг шалгадаг болгосон (commit 9e00b69) |
| multiply(-2, -3) ба divide(0, 5) тест алга | Тестүүд (хязгаарын утга) | Зассан: multiplyBothNegative, divideZeroNumerator тест нэмсэн (commit 9e00b69) |

## Хэсэг 4: PR #2, улаан CI-г зориуд үзэх

PR #2: https://github.com/Azzaya0918/lab15-sqat/pull/2

`percentOf`-ийн зориуд муу хувилбарыг (Percent_Of нэр, {}-гүй if, зайгүй оператор, тестгүй) оруулж, CI-ийн хаалгуудыг нэг нэгээр нь унагасан.

| Commit | Өөрчлөлт | CI | Гол мөр |
|---|---|---|---|
| 46c6fa3 | feat: percent (deliberately bad) | Улаан (Checkstyle) | `You have 6 Checkstyle violations.` |
| 7c0a555 | style: fix checkstyle violations in percentOf | Улаан (JaCoCo) | `lines covered ratio is 0.70, but expected minimum is 0.80` |
| ed0223d | test: cover percentOf including zero divisor | Ногоон | `Tests run: 15`, `All coverage checks have been met.`, `BUILD SUCCESS` |

Логийн нотолгоо: results/pr2-1-checkstyle.txt, results/pr2-2-coverage.txt, results/pr2-3-green.txt.

Яагаад эхний логт JaCoCo-ийн мөр гараагүй вэ: Maven-ий lifecycle үе шатаар дарааллаар ажилладаг (validate, compile, test, package, verify). Checkstyle нь `validate` үе шатанд холбогдсон тул хамгийн түрүүнд ажиллаж, зөрчилтэй бол build тэндээ зогсдог. JaCoCo-ийн хамралтын хаалга `verify` үе шатанд ажилладаг тул эхний логт хүрээгүй. Checkstyle-ийг зассаны дараа л 2-р commit дээр JaCoCo-ийн 0.70 гэсэн мөр гарсан.

## Дүгнэлт

Review нь CI барьж чадахгүй зүйлийг олсон: divide-ийн алдааны мессеж шалгагдаагүй, хоёулаа сөрөг тоо ба хуваагдагч 0 гэсэн хязгаарын тест дутуу байсныг CI ногоон байхад review олсон. CI нь хүний нүдэнд амархан алдагддаг зүйлийг шууд барьсан: 6 хэв маягийн зөрчил болон 70%-ийн хамралтыг секундын дотор улаанаар харуулсан. Миний хувьд ruleset анх Active биш байсан тул шууд push амжилттай болсон нь процессын дүрэм зөвхөн тохиргоогоор хэрэгждэг гэдгийг харуулсан. Лекц 15-ын "жижиг PR, түргэн эргэлт" зарчим батлагдсан: PR #2-ыг 3 жижиг commit болгож хуваасан учир алдаа бүрийн шалтгаан тодорхой, засвар нь нэг алхамтай байсан. Харин PR #1-д revert commit-ууд орсон нь PR-ыг "нэг зүйл хийх" зарчмаас бага зэрэг хазайлгасан. Ганцаараа өөрийн кодыг review хийх нь хэцүү боловч цаг завсарлаад checklist-ээр уншихад өөрийн алдааг олох боломжтой байсан. AI-ийн олдвороос гуравны нэг нь худал дохио байсан нь AI-г эхний шүүлтүүр болгож, эцсийн шийдвэрийг хүн гаргах ёстойг харуулсан. Энэ процессыг (feature branch, PR, ногоон CI, review) курсын бусад төсөлд хэрэглэнэ, учир нь алдааг merge хийхээс өмнө илрүүлдэг.

## results/ дахь файлууд

- mvn-verify-start.txt
- direct-push-rejected.txt
- mvn-verify-pr1.txt
- pr2-1-checkstyle.txt, pr2-2-coverage.txt, pr2-3-green.txt
