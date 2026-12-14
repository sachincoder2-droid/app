package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Ln1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1200Ln1 {
    public static final FU0 a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final List e;
    public static final Set f;
    public static final Set g;
    public static final Set h;

    static {
        C0888In1 c0888In1 = new C0888In1(j("call kol kaul phone fon phon sim dial dail ring number nambar nanbar contact kontakt kantakt kontai"), j("llam ligar ligue ligu cham telef appel anruf chiam telepon panggil numer marca"), j("콜 전화 통화 불러 電話 コール かけて 呼ん 电话 呼叫 打给 โทร звон набер"));
        C0888In1 c0888In2 = new C0888In1(j("invite invait bula bulao bulaa khel khelo game gem chess ches ludo dost"), j("invit convid convoc einlad undang ajak jugar jogar spiel"), j("초대 招待 邀请 邀請 приглас"));
        C0888In1 c0888In3 = new C0888In1(j("match maich mach random rendom randam online onlain anjaan khiladi player khel khelo game gem chess ches ludo carrom karam saanp snake dhundh"), j("partida jugar jogar spiel aleator zufall online"), j("매치 랜덤 マッチ ランダム 匹配 随机 แมตช์ матч случайн"));
        C0888In1 c0888In4 = new C0888In1(j("bhej send sand sent reply ripla message mesej maisej messej msg sms mail mel patha share sheyar forward draft"), j("mensaj mensag messag envi manda mande respond respon nachricht schick send kirim pesan compart captura"), j("메시지 문자 보내 답장 전송 스크린샷 メッセージ 送っ 送信 返信 スクリーンショット スクショ 消息 信息 发送 發送 回复 ส่ง ข้อความ сообщ отправ"));
        C0888In1 c0888In5 = new C0888In1(j("post stor status stetas publish pablish upload aplod share sheyar daal laga"), j("public publi histori estado subir post status story"), j("포스트 스토리 올려 게시 ストーリー 投稿 アップ 发布 上传 โพสต์ опублик"));
        C0888In1 c0888In6 = new C0888In1(j("delete dilit dileet hata mita remove rimoov uninstall aninstal bhool bhul forget unpublish trash"), j("borr elimin apag desinstal exclu supprim losch cancell hapus quita delet"), j("삭제 지워 削除 消して 删除 刪除 ลบ удал"));
        C0888In1 c0888In7 = new C0888In1(j("deploy diploy publish pablish push merge marj online live laiv"), j("public publi despleg deploy"), j("배포 デプロイ 公開 部署 发布"));
        C0888In1 c0888In8 = new C0888In1(j("install instal instol download daunlod"), j("instal descarg baix telecharg herunter unduh"), j("설치 인스톨 다운로드 インストール ダウンロード 安装 下载 ติดตั้ง устан"));
        C0888In1 c0888In9 = new C0888In1(j("save sev contact kontakt kantakt kontai number nambar nanbar block blok naam nam"), j("contact guard salv numer bloque agreg anad adicion"), j("저장 연락처 번호 차단 保存 連絡先 番号 ブロック 联系人 号码"));
        C0888In1 c0888In10 = new C0888In1(j("reply ripla jawab javab javaab handle haindal sambhal auto oto"), j("respond respon contest automat"), j("답장 자동 返信 自動 回复 自动"));
        C0888In1 c0888In11 = new C0888In1(j("lock lok"), j("bloque bloqu pantalla tela apag sperr verrou blocc kunci lock trav"), j("락 록 잠가 잠궈 잠금 잠그 화면 스크린 ロック 画面 ディスプレイ スクリーン 锁 鎖 屏幕 ล็อก блок экран"));
        C0888In1 c0888In12 = new C0888In1(j("naam nam name nem bula"), j("nombre nome llamo llama chamo chama appell heiss nama nom"), j("이름 나메 네임 불러 名前 ネーム 呼ん 名字 ชื่อ имя зовут"));
        C0888In1 c0888In13 = new C0888In1(j("mode mod driving draiv draaiv silent sailent ring vibrat vaibret listen gaadi gadi"), j("modo mode modus conduc manej dirig silenc vibr drive driving"), j("모드 운전 드라이브 무음 진동 モード ドライブ 運転 マナー 模式 驾驶 静音 โหมด режим"));
        C0888In1 c0888In14 = new C0888In1(j("setting seting badal change chenj"), j("config ajust cambi mudar einstell param setting chang"), j("설정 바꿔 변경 設定 変更 变更 设置 更改 ตั้งค่า настрой"));
        C0888In1 c0888In15 = new C0888In1(j("guard gard gaard arm watchman nazar nigrani pehra"), j("guardi vigil proteg guard segur"), j("가드 경비 감시 ガード 警備 監視 守卫 监视"));
        C0888In1 c0888In16 = new C0888In1(j("awaaz awaz aawaz aavaaj avaz voice vois role rol chehra chehara face fes save sev"), j("voz voix stimm cara rostro visage gesicht guard salv"), j("목소리 얼굴 저장 声 顔 保存 声音 脸"));
        FU0 fu0 = new FU0();
        a(fu0, c0888In1, "make_call");
        a(fu0, c0888In2, "play_invite");
        a(fu0, c0888In3, "play_find_match");
        a(fu0, c0888In4, "whatsapp_send_message whatsapp_send_to_number whatsapp_send_file send_screenshot send_sms send_email telegram_send_message telegram_send_file share_file share_text nearby_send share_photo_with_everyone_in_it send_report send_lead_message reply_to_voice_note send_webhook play_message");
        a(fu0, c0888In5, "post_story post_to_social post_photo_to_social publish_content schedule_post instagram facebook");
        a(fu0, c0888In6, "delete_file uninstall_app whatsapp_delete_message delete_website unpublish_website forget_memory forget_face remove_voice drive_trash_file delete_macro delete_rule remove_favorite github_delete_file");
        a(fu0, c0888In7, "deploy_website publish_to_github github_push_changes github_merge_pr");
        a(fu0, c0888In8, "install_app install_apk");
        a(fu0, c0888In9, "save_contact edit_contact block_number");
        a(fu0, c0888In10, "whatsapp_handle_chat set_whatsapp_autoreply");
        a(fu0, c0888In11, "lock_device");
        a(fu0, c0888In12, "set_user_name");
        a(fu0, c0888In13, "set_driving_mode set_listen_mode set_ringer_mode");
        a(fu0, c0888In14, "maya_settings");
        a(fu0, c0888In15, "disarm_guard");
        a(fu0, c0888In16, "set_voice_role enroll_face");
        a = fu0.b();
        b = B52.i("list", "get", "open");
        c = B52.i("confirm", "kanfarm", "konfarm", "kanpharm", "bata", "batao", "bataiye", "bataie", "bataen", "batayen", "batayiye", "boliye", "bolie", "bolo", "kahiye", "bataa", "bataao", "bataaie", "bataaiye", "bataaen", "kahie");
        d = B52.i("the", "and", "for", "you", "your", "hai", "mein", "par", "bhai", "sir", "new", "old", "home", "office", "mobile", "number", "whatsapp", "true", "false", "null", "jio", "airtel");
        e = AbstractC6820pM.i(EnumC1096Kn1.R, EnumC1096Kn1.S, EnumC1096Kn1.T, EnumC1096Kn1.U, EnumC1096Kn1.V);
        f = AbstractC6552oM.t0(j("hai hain hae kya kyu kyun kyon kyoon nahi nahin nhi nai karo kar kro karna karne karke kardo karde kijiye kariye mujhe mujhko mera meri mere tum tumhe tumko tumhara tumhari aap aapka aapki aapko main mai hum ham humko hamara ko ka bhi toh yaar yar accha acha achha achcha theek thik bolo batao bata chalo chal kaise kaisa kaisi kaun kon haan han hanji wala wali wale hoga hogi raha rahi rahe diya diye gaya gayi gaye kuch kuchh abhi bhai bhaiya didi dekho dekh suno sun lagao laga chala chalao chalu bajao gana gaana gaane kaha kahan kahaan aur jao jaao dikhao dikha kholo khol band bandh bhejo bhej bhejna likho likh padho padh uthao utha hatao hata rakho rakh ruko ruk kab yahan wahan idhar udhar arre arey are mummy papa mama baba nana nani dada dadi chacha mausi bua wife husband mom dad uncle aunty screenshot screenshots jaan babu bas bus phir fir wapas vapas dobara thoda zyada jyada kitna kitni kitne baje samay kaam naam nam batti awaaz awaz aawaz kal aaj subah shaam raat din paisa paise rupaye sab sabhi koi kisi isko usko isse usse iska uska inka unka yeh woh yahi wahi matlab lekin magar kyunki chahiye chahie sakta sakti sakte paya payi hua hui hue tha thi hoon hun hota hoti hote liye lie wajah maya myra mayra jarvis friday venom hunter ami tumi apni koro korbe kore dao kemon achi achho ache hobe hoye jabe eta ota amar tomar kotha bhalo the are you what how please can will my and of this that it open play your with for be have has were what's it's i'm don't can't call send show tell set turn off hello hi hey yes yeah yep good bye wake up thank thanks stop start connect screen morning night sorry wait listen sleep go now not why who where when one two three four five music song video photo phone mobile message whatsapp youtube instagram facebook google chrome camera torch flashlight volume lock unlock search close back home next scroll click tap type delete save share download install app apps battery time date weather alarm reminder timer wifi bluetooth settings setting gallery contact contacts number sim website account password login email gmail file files folder game free fire pubg link online offline update sir madam mam bro brother sister friend love baby dear darling boss we they she him her them our their am been would could should there here from about just like want need know"));
        g = AbstractC6552oM.t0(j("que quien como cuando donde por los las una uno unos unas pero porque muy bien gracias hola esta estas estan estoy esto eso ese esa aqui ahi alli ahora nada todo todos tambien tengo tiene tienes quiero quieres puedo puedes vamos manana senor senora usted ustedes ellos ella nosotros hacer hago haces hace dije dijo dicho bueno buena buenos buenas noches dias verdad entonces siempre nunca mucho mucha muchas muchos menos voce voces obrigado obrigada entao isso isto esse essa agora tudo boa noite meu minha seu sua nosso nossa estava foi vou fazer fazendo falar falando falei quer tenho tem tinha muito muita coisa gente amanha hoje ontem onde quando oui je il elle nous vous ils elles est sont suis c'est qu'est les une pour avec mais tres merci bonjour bonsoir d'accord quoi pourquoi voila alors aussi fait faire ich du sie wir ihr ist sind bin bist nicht und oder aber auch ein eine einen mit fur auf wie wer warum wenn dann doch noch schon sehr gut danke bitte nein jetzt hier kann kannst habe hast hat yang tidak untuk dengan saya mereka sudah belum akan dari terima kasih selamat pagi malam siapa kenapa bagaimana dimana kapan io lui lei noi voi loro sono siamo che dove perche anche molto bene grazie ciao allora questo questa quello quella abbiamo hanno fare detto"));
        h = AbstractC6552oM.t0(j("no me a to se de par para es ya si ha he la lo tu mi le ke pe do na te o e os um uma dia bola sale come son sin ja di ho sei chi ki dan ada apa ini itu kita kami bisa ai da das die den dem der man mas tal mami papi amor casa solo sola mal mala bom nao ok okay non in on an as at so is was pas des dans mein wo er anda comment vai"));
    }

    public static final void a(FU0 fu0, C0888In1 c0888In1, String str) {
        Iterator it = j(str).iterator();
        while (it.hasNext()) {
            fu0.put((String) it.next(), c0888In1);
        }
    }

    public static String b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) > 127) {
                String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
                StringBuilder sb = new StringBuilder(strNormalize.length());
                int length2 = strNormalize.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char cCharAt = strNormalize.charAt(i2);
                    if (768 > cCharAt || cCharAt >= 880) {
                        sb.append(cCharAt);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static boolean c(String str, String str2) {
        String string;
        if (!a.containsKey(str)) {
            return false;
        }
        if (str.equals("maya_settings")) {
            return !AbstractC6552oM.B(b, (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null) ? null : string.toLowerCase(Locale.ROOT));
        }
        return true;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            boolean z2 = g(cCharAt) == EnumC1096Kn1.O;
            if (z2 || (cCharAt == '\'' && sb.length() > 0)) {
                if (z2 && Character.isUpperCase(cCharAt) && z) {
                    e(sb, arrayList);
                }
                sb.append(Character.toLowerCase(cCharAt));
                z = z2 && Character.isLowerCase(cCharAt);
            } else {
                e(sb, arrayList);
                z = false;
            }
        }
        e(sb, arrayList);
        return arrayList;
    }

    public static final void e(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            String strT0 = AbstractC5868ln2.t0(sb.toString(), '\'');
            if (strT0.length() > 0) {
                arrayList.add(strT0);
            }
            sb.setLength(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0116  */
    public static C0992Jn1 f(String str, String str2) {
        EnumC1096Kn1 enumC1096Kn1;
        String string;
        int i;
        int iK;
        String string2 = str == null ? "" : str;
        int i2 = 0;
        if (AbstractC5868ln2.K(string2, '<', 0, false, 6) >= 0) {
            StringBuilder sb = new StringBuilder(string2.length());
            int i3 = 0;
            while (i3 < string2.length()) {
                char cCharAt = string2.charAt(i3);
                if (cCharAt != '<' || (iK = AbstractC5868ln2.K(string2, '>', (i = i3 + 1), false, 4)) > i3 + 24 || i > iK) {
                    sb.append(cCharAt);
                    i3++;
                } else {
                    sb.append(' ');
                    i3 = iK + 1;
                }
            }
            string2 = sb.toString();
        }
        if (AbstractC8011tn2.o(string2)) {
            return new C0992Jn1(1, "no-transcript");
        }
        int[] iArr = new int[EnumC1096Kn1.values().length];
        int length = string2.length();
        for (int i4 = 0; i4 < length; i4++) {
            EnumC1096Kn1 enumC1096Kn1G = g(string2.charAt(i4));
            if (enumC1096Kn1G != null) {
                int iOrdinal = enumC1096Kn1G.ordinal();
                iArr[iOrdinal] = iArr[iOrdinal] + 1;
            }
        }
        if (AbstractC0450Ei.L(iArr) == 0) {
            return new C0992Jn1(1, "no-letters");
        }
        if (iArr[1] + iArr[2] >= 2) {
            return new C0992Jn1(2, "own-script");
        }
        EnumC1096Kn1 enumC1096Kn2 = null;
        String lowerCase = (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
        if (lowerCase != null) {
            switch (lowerCase) {
                case "hangul":
                case "korean":
                    enumC1096Kn1 = EnumC1096Kn1.R;
                    break;
                case "japanese":
                    enumC1096Kn1 = EnumC1096Kn1.S;
                    break;
                case "cyrillic":
                    enumC1096Kn1 = EnumC1096Kn1.U;
                    break;
                case "cjk":
                case "han":
                case "kana":
                    enumC1096Kn1 = EnumC1096Kn1.S;
                    break;
                case "thai":
                    enumC1096Kn1 = EnumC1096Kn1.T;
                    break;
                case "chinese":
                    enumC1096Kn1 = EnumC1096Kn1.S;
                    break;
                default:
                    enumC1096Kn1 = null;
                    break;
            }
        } else {
            enumC1096Kn1 = null;
        }
        int i5 = 0;
        for (EnumC1096Kn1 enumC1096Kn3 : e) {
            int i6 = iArr[enumC1096Kn3.ordinal()];
            if (i6 != 0) {
                if (enumC1096Kn3 == enumC1096Kn1) {
                    return new C0992Jn1(2, "own-script");
                }
                i5 += i6;
                if (enumC1096Kn2 == null || i6 > iArr[enumC1096Kn2.ordinal()]) {
                    enumC1096Kn2 = enumC1096Kn3;
                }
            }
        }
        ArrayList<String> arrayListD = d(string2);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (String str3 : arrayListD) {
            String strB = b(str3);
            if (f.contains(strB)) {
                i7++;
            } else {
                int i10 = i2;
                while (true) {
                    if (i10 < str3.length()) {
                        if (str3.charAt(i10) <= 127) {
                            i10++;
                        }
                    } else if (!h.contains(strB)) {
                        if (!g.contains(strB)) {
                            if (strB.length() >= 3) {
                                i9++;
                            }
                        }
                    }
                    i8++;
                }
                i2 = 0;
            }
        }
        if (i7 >= 1) {
            return new C0992Jn1(2, "own-words");
        }
        boolean z = AbstractC5868ln2.K(string2, (char) 191, 0, false, 6) >= 0 || AbstractC5868ln2.K(string2, (char) 161, 0, false, 6) >= 0;
        if (i5 >= 1) {
            return (i9 < 1 || i8 != 0 || z) ? new C0992Jn1(3, "script-".concat(enumC1096Kn2.name().toLowerCase(Locale.ROOT))) : new C0992Jn1(2, "latin-in-far");
        }
        return (i8 >= 2 || (i8 >= 1 && z) || ((z && arrayListD.size() >= 2) || (i8 >= 1 && arrayListD.size() == 1))) ? new C0992Jn1(3, "latin-foreign") : new C0992Jn1(2, "latin-plain");
    }

    public static EnumC1096Kn1 g(char c2) {
        EnumC1096Kn1 enumC1096Kn1 = EnumC1096Kn1.O;
        if ('A' <= c2 && c2 < '[') {
            return enumC1096Kn1;
        }
        if ('a' <= c2 && c2 < '{') {
            return enumC1096Kn1;
        }
        if (192 <= c2 && c2 < 592 && c2 != 215 && c2 != 247) {
            return enumC1096Kn1;
        }
        if (7680 <= c2 && c2 < 7936) {
            return enumC1096Kn1;
        }
        if (128 > c2 || c2 >= 192) {
            if ((2304 <= c2 && c2 < 3584) || ((43232 <= c2 && c2 < 43264) || (7376 <= c2 && c2 < 7424))) {
                return EnumC1096Kn1.P;
            }
            if ((1536 <= c2 && c2 < 1792) || ((1872 <= c2 && c2 < 1920) || ((2208 <= c2 && c2 < 2304) || ((64336 <= c2 && c2 < 65024) || (65136 <= c2 && c2 < 65280))))) {
                return EnumC1096Kn1.Q;
            }
            if ((44032 <= c2 && c2 < 55216) || ((4352 <= c2 && c2 < 4608) || (12592 <= c2 && c2 < 12688))) {
                return EnumC1096Kn1.R;
            }
            if ((12352 <= c2 && c2 < 12544) || ((12784 <= c2 && c2 < 12800) || ((13312 <= c2 && c2 < 19904) || ((19968 <= c2 && c2 < 40960) || ((63744 <= c2 && c2 < 64256) || (65382 <= c2 && c2 < 65440)))))) {
                return EnumC1096Kn1.S;
            }
            if (3584 <= c2 && c2 < 3712) {
                return EnumC1096Kn1.T;
            }
            if (1024 <= c2 && c2 < 1328) {
                return EnumC1096Kn1.U;
            }
            if (Character.isLetter(c2)) {
                return EnumC1096Kn1.V;
            }
        }
        return null;
    }

    public static ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            boolean z2 = 'a' <= cCharAt && cCharAt < '{';
            boolean z3 = '0' <= cCharAt && cCharAt < ':';
            if (z2) {
                if (z) {
                    i(sb, arrayList);
                }
                sb.append(cCharAt);
                z = false;
            } else if (z3) {
                if (!z) {
                    i(sb, arrayList);
                }
                sb.append(cCharAt);
                z = true;
            } else {
                i(sb, arrayList);
            }
        }
        i(sb, arrayList);
        return arrayList;
    }

    public static final void i(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            AbstractC3708dj.q(sb, arrayList, 0);
        }
    }

    public static ArrayList j(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
