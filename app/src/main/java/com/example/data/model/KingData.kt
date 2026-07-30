package com.example.data.model

enum class JoseonEra(val displayName: String, val startYear: Int, val endYear: Int) {
    ALL("전체 시대", 1392, 1910),
    EARLY("조선 전기 (태조~연산군)", 1392, 1506),
    MIDDLE("조선 중기 (중종~경종)", 1506, 1724),
    LATE("조선 후기 (영조~순종)", 1724, 1910)
}

data class KingInfo(
    val id: String,
    val name: String,             // e.g. "세종"
    val fullName: String,         // e.g. "세종대왕"
    val templeName: String,       // e.g. "세종 (世宗)"
    val sillokTitle: String,      // e.g. "세종실록"
    val reignPeriod: String,      // e.g. "1418 ~ 1450"
    val startYear: Int,
    val endYear: Int,
    val era: JoseonEra,
    val summary: String,
    val keyTopics: List<String>
)

object KingCatalog {
    val kings = listOf(
        KingInfo(
            id = "taejo",
            name = "태조",
            fullName = "태조 이성계",
            templeName = "태조 (太祖)",
            sillokTitle = "태조실록",
            reignPeriod = "1392 ~ 1398",
            startYear = "1392".toInt(),
            endYear = "1398".toInt(),
            era = JoseonEra.EARLY,
            summary = "조선의 개국 국왕. 한양으로 수도를 이전하고 유교 국가의 기틀을 마련하였습니다.",
            keyTopics = listOf("조선 개국", "한양 수도 이전", "정도전", "과전법")
        ),
        KingInfo(
            id = "jeongjong",
            name = "정종",
            fullName = "정종 이경",
            templeName = "정종 (定宗)",
            sillokTitle = "정종실록",
            reignPeriod = "1398 ~ 1400",
            startYear = 1398,
            endYear = 1400,
            era = JoseonEra.EARLY,
            summary = "조선 제2대 국왕. 왕자의 난 이후 왕위에 올라 짧은 통치 후 태종에게 선위하였습니다.",
            keyTopics = listOf("개경 환도", "도평의사사 개편", "제1차 왕자의 난")
        ),
        KingInfo(
            id = "taejong",
            name = "태종",
            fullName = "태종 이방원",
            templeName = "태종 (太宗)",
            sillokTitle = "태종실록",
            reignPeriod = "1400 ~ 1418",
            startYear = 1400,
            endYear = 1418,
            era = JoseonEra.EARLY,
            summary = "조선 제3대 국왕. 6조 직계제 시행, 호패법 실시, 사병 척결 등으로 왕권을 크게 강화하였습니다.",
            keyTopics = listOf("호패법", "6조 직계제", "신문고", "사병 척결")
        ),
        KingInfo(
            id = "sejong",
            name = "세종",
            fullName = "세종대왕 이도",
            templeName = "세종 (世宗)",
            sillokTitle = "세종실록",
            reignPeriod = "1418 ~ 1450",
            startYear = 1418,
            endYear = 1450,
            era = JoseonEra.EARLY,
            summary = "조선 제4대 국왕. 훈민정음 창제, 집현전 학사 육성, 4군 6진 개척, 과학기술과 민족문화의 황금기를 이루었습니다.",
            keyTopics = listOf("훈민정음", "집현전", "4군 6진", "측우기", "농사직설", "자격루")
        ),
        KingInfo(
            id = "munjong",
            name = "문종",
            fullName = "문종 이향",
            templeName = "문종 (文宗)",
            sillokTitle = "문종실록",
            reignPeriod = "1450 ~ 1452",
            startYear = 1450,
            endYear = 1452,
            era = JoseonEra.EARLY,
            summary = "조선 제5대 국왕. 화차 발명 및 군제 정비 등 국방과 학문에 뛰어났으나 요절하였습니다.",
            keyTopics = listOf("문종화차", "고려사 편찬", "병장창편")
        ),
        KingInfo(
            id = "danjong",
            name = "단종",
            fullName = "단종 이홍위",
            templeName = "단종 (端宗)",
            sillokTitle = "단종실록",
            reignPeriod = "1452 ~ 1455",
            startYear = 1452,
            endYear = 1455,
            era = JoseonEra.EARLY,
            summary = "조선 제6대 국왕. 어린 나이에 즉위하여 수양대군의 계유정난으로 노산군으로 감봉되어 유배되었습니다.",
            keyTopics = listOf("계유정난", "사육신", "생육신", "영월 유배")
        ),
        KingInfo(
            id = "sejo",
            name = "세조",
            fullName = "세조 이유 (수양대군)",
            templeName = "세조 (世祖)",
            sillokTitle = "세조실록",
            reignPeriod = "1455 ~ 1468",
            startYear = 1455,
            endYear = 1468,
            era = JoseonEra.EARLY,
            summary = "조선 제7대 국왕. 중앙집권 강화, 경국대전 착수, 직전법 실시 및 군제 정비를 추진하였습니다.",
            keyTopics = listOf("경국대전 편찬 착수", "직전법", "보법", "이시애의 난")
        ),
        KingInfo(
            id = "yejong",
            name = "예종",
            fullName = "예종 이황",
            templeName = "예종 (睿宗)",
            sillokTitle = "예종실록",
            reignPeriod = "1468 ~ 1469",
            startYear = 1468,
            endYear = 1469,
            era = JoseonEra.EARLY,
            summary = "조선 제8대 국왕. 경국대전 완성을 앞두고 14개월의 짧은 재위 후 서거하였습니다.",
            keyTopics = listOf("남이의 옥", "경국대전 완성 준비")
        ),
        KingInfo(
            id = "seongjong",
            name = "성종",
            fullName = "성종 이혈",
            templeName = "성종 (成宗)",
            sillokTitle = "성종실록",
            reignPeriod = "1469 ~ 1494",
            startYear = 1469,
            endYear = 1494,
            era = JoseonEra.EARLY,
            summary = "조선 제9대 국왕. 《경국대전》을 완성·반포하고 홍문관을 설치하여 유교적 문치주의를 확립하였습니다.",
            keyTopics = listOf("경국대전 완성", "홍문관", "동국여지승람", "사림파 등용")
        ),
        KingInfo(
            id = "yeonsangun",
            name = "연산군",
            fullName = "연산군 이융",
            templeName = "연산군 (燕山君)",
            sillokTitle = "연산군일기",
            reignPeriod = "1494 ~ 1506",
            startYear = 1494,
            endYear = 1506,
            era = JoseonEra.EARLY,
            summary = "조선 제10대 국왕. 무오사화와 갑자사화를 일으켜 폭정을 거듭하다 중종반정으로 폐위되었습니다.",
            keyTopics = listOf("무오사화", "갑자사화", "중종반정", "언문 금지")
        ),
        KingInfo(
            id = "jungjong",
            name = "중종",
            fullName = "중종 이역",
            templeName = "중종 (中宗)",
            sillokTitle = "중종실록",
            reignPeriod = "1506 ~ 1544",
            startYear = 1506,
            endYear = 1544,
            era = JoseonEra.MIDDLE,
            summary = "조선 제11대 국왕. 조광조를 등용하여 개혁정치를 추진했으나 기묘사화로 좌절되었습니다.",
            keyTopics = listOf("조광조 개혁", "소학 보급", "기묘사화", "삼포왜란")
        ),
        KingInfo(
            id = "injong",
            name = "인종",
            fullName = "인종 이호",
            templeName = "인종 (仁宗)",
            sillokTitle = "인종실록",
            reignPeriod = "1544 ~ 1545",
            startYear = 1544,
            endYear = 1545,
            era = JoseonEra.MIDDLE,
            summary = "조선 제12대 국왕. 효성이 지극하고 조광조 등의 신원을 추진했으나 8개월 만에 서거하였습니다.",
            keyTopics = listOf("현량과 부활", "조광조 신원")
        ),
        KingInfo(
            id = "myeongjong",
            name = "명종",
            fullName = "명종 이환",
            templeName = "명종 (明宗)",
            sillokTitle = "명종실록",
            reignPeriod = "1545 ~ 1567",
            startYear = 1545,
            endYear = 1567,
            era = JoseonEra.MIDDLE,
            summary = "조선 제13대 국왕. 문정왕후의 수렴청정과 외척 정치(을사사화) 속에서 임꺽정의 난이 발생하였습니다.",
            keyTopics = listOf("을사사화", "임꺽정의 난", "직전법 폐지", "비변사 정식화")
        ),
        KingInfo(
            id = "seonjo",
            name = "선조",
            fullName = "선조 이연",
            templeName = "선조 (宣祖)",
            sillokTitle = "선조실록",
            reignPeriod = "1567 ~ 1608",
            startYear = 1567,
            endYear = 1608,
            era = JoseonEra.MIDDLE,
            summary = "조선 제14대 국왕. 붕당정치가 시작되었으며, 임진왜란과 정유재란이라는 민족의 대란을 겪었습니다.",
            keyTopics = listOf("임진왜란", "이순신", "붕당정치 (동인/서인)", "광해군 세자 립")
        ),
        KingInfo(
            id = "gwanghaegun",
            name = "광해군",
            fullName = "광해군 이혼",
            templeName = "광해군 (光海君)",
            sillokTitle = "광해군일기",
            reignPeriod = "1608 ~ 1623",
            startYear = 1608,
            endYear = 1623,
            era = JoseonEra.MIDDLE,
            summary = "조선 제15대 국왕. 대동법 경기도 실시, 동의보감 완성, 명·청 교체기 중립외교를 펼쳤으나 인조반정으로 폐위되었습니다.",
            keyTopics = listOf("중립외교 (강홍립)", "대동법 실시", "동의보감 완성", "인조반정")
        ),
        KingInfo(
            id = "injo",
            name = "인조",
            fullName = "인조 이종",
            templeName = "인조 (仁祖)",
            sillokTitle = "인조실록",
            reignPeriod = "1623 ~ 1649",
            startYear = 1623,
            endYear = 1649,
            era = JoseonEra.MIDDLE,
            summary = "조선 제16대 국왕. 친명배금 정책으로 정묘호란과 병자호란을 겪고 삼전도의 굴욕을 맛보았습니다.",
            keyTopics = listOf("정묘호란", "병자호란", "삼전도의 굴욕", "소현세자 사망")
        ),
        KingInfo(
            id = "hyojong",
            name = "효종",
            fullName = "효종 이호",
            templeName = "효종 (孝宗)",
            sillokTitle = "효종실록",
            reignPeriod = "1649 ~ 1659",
            startYear = 1649,
            endYear = 1659,
            era = JoseonEra.MIDDLE,
            summary = "조선 제17대 국왕. 송시열 등과 함께 청나라를 치기 위한 북벌운동을 추진하였습니다.",
            keyTopics = listOf("북벌운동", "송시열", "나선정벌", "대동법 충청도 확대")
        ),
        KingInfo(
            id = "hyeonjong",
            name = "현종",
            fullName = "현종 이연",
            templeName = "현종 (顯宗)",
            sillokTitle = "현종실록",
            reignPeriod = "1659 ~ 1674",
            startYear = 1659,
            endYear = 1674,
            era = JoseonEra.MIDDLE,
            summary = "조선 제18대 국왕. 효종과 효종비의 상복 착용 기간을 두고 예송논쟁(기해예송, 갑인예송)이 크게 격화되었습니다.",
            keyTopics = listOf("기해예송", "갑인예송", "경신대기근", "대동법 전라도 확대")
        ),
        KingInfo(
            id = "sukjong",
            name = "숙종",
            fullName = "숙종 이순",
            templeName = "숙종 (肅宗)",
            sillokTitle = "숙종실록",
            reignPeriod = "1674 ~ 1720",
            startYear = 1674,
            endYear = 1720,
            era = JoseonEra.MIDDLE,
            summary = "조선 제19대 국왕. 환국정치로 왕권을 강화하고, 상평통보 전국 유통 및 백두산정계비를 세웠습니다.",
            keyTopics = listOf("환국정치 (경신/기사/갑술환국)", "상평통보 유통", "백두산정계비", "안용복 독도 수호")
        ),
        KingInfo(
            id = "gyeongjong",
            name = "경종",
            fullName = "경종 이윤",
            templeName = "경종 (景宗)",
            sillokTitle = "경종실록",
            reignPeriod = "1720 ~ 1724",
            startYear = 1720,
            endYear = 1724,
            era = JoseonEra.MIDDLE,
            summary = "조선 제20대 국왕. 병약한 가운데 노론과 소론의 격렬한 세제 연잉군 대리청정 대립(신임사화)을 겪었습니다.",
            keyTopics = listOf("신임사화", "노론 소론 대립", "연잉군 세제 책봉")
        ),
        KingInfo(
            id = "yeongjo",
            name = "영조",
            fullName = "영조 이금",
            templeName = "영조 (英祖)",
            sillokTitle = "영조실록",
            reignPeriod = "1724 ~ 1776",
            startYear = 1724,
            endYear = 1776,
            era = JoseonEra.LATE,
            summary = "조선 제21대 국왕. 탕평책을 시행하여 붕당을 완화하고 균역법 제정 및 《속대전》을 편찬하였습니다.",
            keyTopics = listOf("탕평책", "균역법", "속대전", "사도세자 임오화변", "청계천 준설")
        ),
        KingInfo(
            id = "jeongjo",
            name = "정조",
            fullName = "정조 이산",
            templeName = "정조 (正祖)",
            sillokTitle = "정조실록",
            reignPeriod = "1776 ~ 1800",
            startYear = 1776,
            endYear = 1800,
            era = JoseonEra.LATE,
            summary = "조선 제22대 국왕. 규장각 설치, 수원화성 축조, 신해통공(금난전권 폐지) 및 장용영 창설로 조선의 부흥을 이끌었습니다.",
            keyTopics = listOf("규장각", "수원화성", "신해통공", "장용영", "대전통편", "초계문신제")
        ),
        KingInfo(
            id = "sunjo",
            name = "순조",
            fullName = "순조 이공",
            templeName = "순조 (純祖)",
            sillokTitle = "순조실록",
            reignPeriod = "1800 ~ 1834",
            startYear = 1800,
            endYear = 1834,
            era = JoseonEra.LATE,
            summary = "조선 제23대 국왕. 안동 김씨의 세도정치가 시작되었으며 홍경래의 난과 신유박해가 발생하였습니다.",
            keyTopics = listOf("세도정치", "홍경래의 난", "신유박해 (천주교)", "공노비 해방")
        ),
        KingInfo(
            id = "heonjong",
            name = "헌종",
            fullName = "헌종 이환",
            templeName = "헌종 (憲宗)",
            sillokTitle = "헌종실록",
            reignPeriod = "1834 ~ 1849",
            startYear = 1834,
            endYear = 1849,
            era = JoseonEra.LATE,
            summary = "조선 제24대 국왕. 풍양 조씨 세도정치와 기해박해, 김대건 신부의 순교 등이 있었습니다.",
            keyTopics = listOf("풍양 조씨 세도정치", "기해박해", "김대건 신부 순교", "동국사략")
        ),
        KingInfo(
            id = "cheoljong",
            name = "철종",
            fullName = "철종 이원범 (강화도령)",
            templeName = "철종 (哲宗)",
            sillokTitle = "철종실록",
            reignPeriod = "1849 ~ 1863",
            startYear = 1849,
            endYear = 1863,
            era = JoseonEra.LATE,
            summary = "조선 제25대 국왕. 안동 김씨 세도정치 수탈과 삼정의 문란으로 임술농민봉기가 전국적으로 발생하였습니다.",
            keyTopics = listOf("강화도령", "삼정의 문란", "임술농민봉기", "삼정이정청")
        ),
        KingInfo(
            id = "gojong",
            name = "고종",
            fullName = "고종 이형 (대한제국 광무제)",
            templeName = "고종 (高宗)",
            sillokTitle = "고종실록",
            reignPeriod = "1863 ~ 1907",
            startYear = 1863,
            endYear = 1907,
            era = JoseonEra.LATE,
            summary = "조선 제26대 국왕이자 대한제국 제1대 황제. 흥선대원군의 개혁, 강화도조약, 갑오개혁, 대한제국 선포 및 헤이그 특사를 파견하였습니다.",
            keyTopics = listOf("흥선대원군 개혁", "강화도 조약", "갑오개혁", "대한제국 선포", "헤이그 특사")
        ),
        KingInfo(
            id = "sunjong",
            name = "순종",
            fullName = "순종 이척 (대한제국 융희제)",
            templeName = "순종 (純宗)",
            sillokTitle = "순종실록",
            reignPeriod = "1907 ~ 1910",
            startYear = 1907,
            endYear = 1910,
            era = JoseonEra.LATE,
            summary = "조선 제27대 국왕이자 대한제국 제2대 황제. 일제의 강압 속에 경술국치(한일병합)로 왕조의 막을 내렸습니다.",
            keyTopics = listOf("군대 해산", "정미의병", "경술국치 (1910)")
        )
    )

    fun findKingByName(name: String): KingInfo? {
        val clean = name.trim().removeSuffix("실록").removeSuffix("일기").removeSuffix("대왕")
        return kings.find { it.name == clean || it.fullName.contains(clean) || it.templeName.contains(clean) }
    }
}
