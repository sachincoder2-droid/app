package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.automation.MayaNotificationListener;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ET2 {
    public static final Set c = B52.i(EnumC8978xP2.NEVER_TYPED, EnumC8978xP2.BOX_UNREADABLE);
    public static final List d = AbstractC6820pM.i("voice", "ptt", "record", "mic");
    public static final List e = AbstractC6820pM.i("voice message", "voice note", "record");
    public static final List f = AbstractC6820pM.i("voice_note", "ptt", "audio_seekbar", "audio_seek", "seekbar", "duration", "audio_file");
    public static final List g = AbstractC6820pM.i("voice message", "voice note", "audio", "play");
    public final Context a;
    public volatile boolean b;

    public ET2(Context context) {
        this.a = context;
    }

    public static void M(int i, String str, US2 us2) {
        String lowerCase = us2.name().toLowerCase(Locale.ROOT);
        StringBuilder sbK = AbstractC0094Ax.k("select try=", i, " how=", str, " state=");
        sbK.append(lowerCase);
        i(sbK.toString());
    }

    public static final Exception P(ET2 et2, MayaAccessibilityService mayaAccessibilityService, Intent intent) {
        Object nu1;
        try {
            try {
                mayaAccessibilityService.startActivity(intent);
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (OU1.a(nu1) != null) {
                et2.a.startActivity(intent);
            }
            return null;
        } catch (Exception e2) {
            return e2;
        }
    }

    public static Object W(AbstractC4710hU abstractC4710hU) {
        return C3775e.a.a(2500L, abstractC4710hU);
    }

    public static RS2 X() {
        return new RS2(C3775e.f(), false, false, false, "needs_permission", null, 46);
    }

    public static AccessibilityNodeInfo Z(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        C9632zr c9632zrK = mayaAccessibilityService.K();
        int i = 0;
        for (AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(); parent != null && i < 5; parent = parent.getParent()) {
            i++;
            CharSequence className = parent.getClassName();
            if ((className != null && (string = className.toString()) != null && AbstractC8011tn2.l(string, "RadioButton", false)) || parent.isCheckable()) {
                return parent;
            }
            C9632zr c9632zrE = MayaAccessibilityService.e(parent);
            if (c9632zrE != null && c9632zrE.g() >= ((double) c9632zrK.g()) * 0.9d && c9632zrE.f() <= c9632zrK.f() / 4) {
                return parent;
            }
        }
        return null;
    }

    public static final AccessibilityNodeInfo a(ET2 et2, MayaAccessibilityService mayaAccessibilityService) {
        et2.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoR = mayaAccessibilityService.r();
        if (accessibilityNodeInfoR != null) {
            Rect rectD = MayaAccessibilityService.d(accessibilityNodeInfoR);
            if (rectD == null) {
                return accessibilityNodeInfoR;
            }
            if (rectD.top > ((double) mayaAccessibilityService.K().f()) * 0.5d) {
                return accessibilityNodeInfoR;
            }
        }
        return null;
    }

    public static String c0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (AbstractC8011tn2.u(string, "00", false)) {
            string = AbstractC5868ln2.A(2, string);
        }
        StringBuilder sb2 = new StringBuilder();
        int length2 = str2.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char cCharAt2 = str2.charAt(i2);
            if (Character.isDigit(cCharAt2)) {
                sb2.append(cCharAt2);
            }
        }
        String string2 = sb2.toString();
        if (string2.length() == 0) {
            string2 = "91";
        }
        if (string.length() >= 10 && AbstractC8011tn2.u(string, "0", false)) {
            string = AbstractC5868ln2.A(1, string);
        }
        int length3 = string.length();
        if (9 <= length3 && length3 < 11) {
            return string2.concat(string);
        }
        int length4 = string.length();
        if (11 > length4 || length4 >= 16) {
            return null;
        }
        return string;
    }

    public static void d0(String str, int i, boolean z) {
        File file = AbstractC3806e6.a;
        AbstractC8442vP2.j(AbstractC0094Ax.k("WA status tap try=", i, " how=", str, " selected="), z);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b1  */
    public static RS2 g(ET2 et2, EnumC8978xP2 enumC8978xP2, EnumC8710wP2 enumC8710wP2, String str, String str2, String str3, String str4, int i) {
        String strE;
        String str5;
        StringBuilder sbN;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z;
        EnumC8710wP2 enumC8710wP3 = (i & 2) != 0 ? EnumC8710wP2.Q : enumC8710wP2;
        String str12 = (i & 4) != 0 ? "" : str;
        String str13 = (i & 8) != 0 ? "message" : str2;
        String str14 = (i & 16) != 0 ? "" : str3;
        String str15 = (i & 32) != 0 ? "" : str4;
        et2.getClass();
        File file = AbstractC3806e6.a;
        String strName = enumC8978xP2.name();
        Locale locale = Locale.ROOT;
        AbstractC3806e6.c("WA fail kind=" + strName.toLowerCase(locale) + " job=" + enumC8710wP3.name().toLowerCase(locale));
        StringBuilder sb = new StringBuilder("Ek baar ");
        String str16 = enumC8710wP3.P;
        String strH = NK.h(sb, str16, " dobara call karo.");
        int iOrdinal = enumC8978xP2.ordinal();
        String str17 = enumC8710wP3.O;
        switch (iOrdinal) {
            case 0:
                strE = AbstractC6079mb1.e("Is phone pe WhatsApp (ya WhatsApp Business) install nahi mila — ", str17, ". User ko yahi batao.");
                String strJ = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 1:
                strE = AbstractC7055qD2.k(AbstractC8011tn2.o(str14) ? AbstractC6079mb1.e("'", str12, "' ka saved number") : AbstractC6079mb1.e("Number '", str14, "'"), " sahi nahi lag raha — ", str17, ". User se poora number country code ke saath poochho.");
                String strJ2 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ2, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 2:
                StringBuilder sbN2 = AbstractC0094Ax.n("WhatsApp ka chat link khul nahi paya", AbstractC8011tn2.o(str14) ? "" : AbstractC6079mb1.e(" (", str14, ")"), " — ", str17, ". ");
                sbN2.append(strH);
                strE = sbN2.toString();
                String strJ3 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ3, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 3:
                strE = AbstractC6079mb1.f("'", str12, "' contacts me hai par WhatsApp pe unki chat nahi khuli, shayad wo WhatsApp pe nahi hain — ", str17, ". User ko yahi batao.");
                String strJ4 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ4, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 4:
                strE = AbstractC6079mb1.f("WhatsApp screen pe aaya hi nahi (Android ne background se kholne nahi diya, ya phone lock hai) — ", str17, ". User se kaho phone unlock karke ek baar WhatsApp khol dein, phir ", str16, " dobara.");
                String strJ5 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ5, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 5:
                strE = AbstractC6079mb1.e("WhatsApp screen pe aaya hi nahi, is phone ki ek permission background se app kholne nahi deti — ", str17, ".");
                String strJ6 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ6, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 6:
                str5 = "WhatsApp khul gaya par uska search bar nahi mila — ";
                strE = AbstractC1258Mc0.j(str5, str17, ". ", strH);
                String strJ7 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ7, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 7:
                str5 = "WhatsApp ka search khula nahi, search box aaya hi nahi — ";
                strE = AbstractC1258Mc0.j(str5, str17, ". ", strH);
                String strJ8 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ8, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 8:
                StringBuilder sbN3 = AbstractC0094Ax.n("WhatsApp ke search me '", str12, "' type nahi ho paya — ", str17, ". ");
                sbN3.append(strH);
                strE = sbN3.toString();
                String strJ9 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ9, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 9:
                strE = AbstractC6079mb1.f("WhatsApp ke search me '", str12, "' naam ki koi chat nahi mili — ", str17, ". User se poochho naam WhatsApp me kaise saved hai.");
                String strJ10 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ10, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 10:
                StringBuilder sbN4 = AbstractC0094Ax.n("WhatsApp search me '", str12, "' dikha aur tap kiya, par chat khuli nahi — ", str17, ". ");
                sbN4.append(strH);
                strE = sbN4.toString();
                String strJ11 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ11, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 11:
                sbN = AbstractC0094Ax.n("'", str12, "' dhundha to '", str14, "' ki chat khul gayi, ye wo chat nahi hai — ");
                str6 = ". User se poochho naam WhatsApp me kaise saved hai, phir usi naam se dobara.";
                strE = NK.h(sbN, str17, str6);
                String strJ12 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ12, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 12:
                StringBuilder sbN5 = AbstractC0094Ax.n("'", str12, "' ki chat khuli par message likhne ka box nahi mila — kuch type nahi hua, ", str13, " bheja NAHI. ");
                sbN5.append(strH);
                strE = sbN5.toString();
                String strJ13 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ13, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case TYPE_UINT32_VALUE:
                StringBuilder sbN6 = AbstractC0094Ax.n("'", str12, "' ki chat khuli par box me text likh nahi payi — ", str13, " bheja NAHI. ");
                sbN6.append(strH);
                strE = sbN6.toString();
                String strJ14 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ14, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case TYPE_ENUM_VALUE:
                str7 = "Chat khuli par likha hua text box me dikha hi nahi — Send dabaya NAHI, ";
                strE = AbstractC1258Mc0.j(str7, str13, " bheja NAHI. ", strH);
                String strJ15 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ15, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case TYPE_SFIXED32_VALUE:
                str7 = "Chat ka message box screen pe padh nahi payi — Send dabaya NAHI, ";
                strE = AbstractC1258Mc0.j(str7, str13, " bheja NAHI. ", strH);
                String strJ16 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ16, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 16:
                str8 = "Text box me likh diya par WhatsApp ka Send button nahi mila — dabaya NAHI, ";
                str9 = " bheja NAHI (box me pada hai). ";
                strE = AbstractC6079mb1.f(str8, str13, str9, strH, " Wo isi khuli chat me bhejegi.");
                String strJ17 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ17, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case TYPE_SINT32_VALUE:
                str8 = "Send dabaya par ";
                str9 = " abhi bhi WhatsApp ke box me pada hai — bheja NAHI gaya. ";
                strE = AbstractC6079mb1.f(str8, str13, str9, strH, " Wo isi khuli chat me bhejegi.");
                String strJ18 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ18, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case TYPE_SINT64_VALUE:
                str10 = "Send dabaya, par uske baad message box padh nahi payi — ";
                str11 = " gaya ya nahi, pakka NAHI pata. User se kaho WhatsApp me ek baar dekh lein; bina dekhe dobara mat bhejna, warna do baar ja sakta hai.";
                strE = AbstractC6079mb1.e(str10, str13, str11);
                String strJ19 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ19, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                str7 = "Send dabane se pehle hi WhatsApp ki screen badal gayi, text box se hat gaya — maine Send dabaya NAHI, ";
                strE = AbstractC1258Mc0.j(str7, str13, " bheja NAHI. ", strH);
                String strJ110 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ110, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 20:
                str10 = "Beech me WhatsApp screen se hat gaya (doosra app saamne aa gaya) — Send dabaya hi NAHI, ";
                str11 = " bheja NAHI. Wo WhatsApp ke box me type hua pada ho sakta hai. User ko seedha batao ki nahi gaya; 'bhej diya' mat bolna.";
                strE = AbstractC6079mb1.e(str10, str13, str11);
                String strJ111 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ111, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 21:
                str10 = "Send dabaya tha, par uske baad WhatsApp screen se hat gaya — ";
                str11 = " gaya ya nahi, pakka NAHI pata. User ko kaho WhatsApp me dekh le; bina dekhe dobara mat bhejna, warna do baar ja sakta hai.";
                strE = AbstractC6079mb1.e(str10, str13, str11);
                String strJ112 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ112, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 22:
                str10 = "User ke kehne pe rok diya — Send dabaya hi NAHI, ";
                str11 = " bheja NAHI.";
                strE = AbstractC6079mb1.e(str10, str13, str11);
                String strJ113 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ113, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 23:
                strE = AbstractC1258Mc0.j("'", str12, "' ki chat khuli par usme koi message padh nahi payi, screen pe shayad kuch aur aa gaya — ", strH);
                String strJ114 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ114, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                sbN = AbstractC0094Ax.n("'", str12, "' ki chat khuli par WhatsApp ka ", str14, " button nahi mila — ");
                str6 = ". User ko batao; normal call make_call se ho sakti hai.";
                strE = NK.h(sbN, str17, str6);
                String strJ115 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ115, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            case 25:
                StringBuilder sbN7 = AbstractC0094Ax.n("WhatsApp ka ", str14, " button mila par dab nahi paya — ", str17, ". ");
                sbN7.append(strH);
                strE = sbN7.toString();
                String strJ116 = AbstractC3708dj.j(strE, str15);
                if (enumC8978xP2 == EnumC8978xP2.NO_SUCH_CHAT) {
                    z = true;
                } else {
                    z = false;
                }
                return new RS2(strJ116, false, z, false, enumC8978xP2.O, enumC8978xP2, 10);
            default:
                throw new C6288nN();
        }
    }

    public static void i(String str) {
        File file = AbstractC3806e6.a;
        PU1.f("WA file ", str);
    }

    public static String j(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null && (string = text.toString()) != null && (string2 = AbstractC5868ln2.s0(string).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            String strJ = j(accessibilityNodeInfo.getChild(i));
            if (strJ != null) {
                return strJ;
            }
        }
        return null;
    }

    public static final boolean l(ET2 et2, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        et2.getClass();
        if (o(accessibilityNodeInfo)) {
            return true;
        }
        if (i >= 3) {
            return false;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (l(et2, accessibilityNodeInfo.getChild(i2), i + 1)) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        mayaAccessibilityService.getClass();
        Rect rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
        if (rectD == null) {
            return true;
        }
        return ((double) rectD.top) > ((double) mayaAccessibilityService.K().f()) * 0.12d;
    }

    public static boolean o(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        String lowerCase = null;
        String lowerCase2 = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
        if (lowerCase2 == null) {
            lowerCase2 = "";
        }
        String strJ0 = AbstractC5868ln2.j0(lowerCase2, '/', lowerCase2);
        List list = d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strJ0, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (string = contentDescription.toString()) != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
        }
        String str = lowerCase != null ? lowerCase : "";
        if (!(!AbstractC8011tn2.o(str))) {
            return false;
        }
        List list2 = e;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (AbstractC5868ln2.x(str, (String) it2.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ Object u(ET2 et2, MayaAccessibilityService mayaAccessibilityService, String str, boolean z, C50 c50, EnumC8710wP2 enumC8710wP2, AbstractC4710hU abstractC4710hU, int i) {
        return et2.t(mayaAccessibilityService, str, (i & 4) != 0 ? false : z, (i & 8) != 0, (i & 16) != 0 ? null : c50, (i & 32) != 0 ? EnumC8710wP2.Q : enumC8710wP2, abstractC4710hU);
    }

    public final ArrayList A(MayaAccessibilityService mayaAccessibilityService, boolean z) {
        ArrayList arrayListB = B(mayaAccessibilityService);
        if (z || (!arrayListB.isEmpty())) {
            return arrayListB;
        }
        List listN = mayaAccessibilityService.n(k().concat(":id/conversations_row_contact_name"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            CharSequence text = ((AccessibilityNodeInfo) obj).getText();
            if (!(text == null || AbstractC8011tn2.o(text))) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        return arrayList != null ? arrayList : mayaAccessibilityService.i(new C2080Tz2(16, this, mayaAccessibilityService));
    }

    public final ArrayList B(MayaAccessibilityService mayaAccessibilityService) {
        List listN = mayaAccessibilityService.n(k().concat(":id/contactpicker_row_name"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            CharSequence text = ((AccessibilityNodeInfo) obj).getText();
            if (!(text == null || AbstractC8011tn2.o(text))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final AccessibilityNodeInfo C(MayaAccessibilityService mayaAccessibilityService, String str, boolean z) {
        Object obj;
        Object next;
        String string;
        String string2;
        String string3 = AbstractC5868ln2.s0(str).toString();
        Iterator it = A(mayaAccessibilityService, z).iterator();
        do {
            obj = null;
            string = null;
            string = null;
            if (it.hasNext()) {
                next = it.next();
                CharSequence text = ((AccessibilityNodeInfo) next).getText();
                if (text != null && (string2 = text.toString()) != null) {
                    string = AbstractC5868ln2.s0(string2).toString();
                }
            }
            return (AccessibilityNodeInfo) obj;
        } while (!AbstractC8011tn2.n(string, string3));
        obj = next;
        return (AccessibilityNodeInfo) obj;
    }

    public final AccessibilityNodeInfo D(MayaAccessibilityService mayaAccessibilityService) {
        Object next;
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/search_src_text", mayaAccessibilityService);
        if (accessibilityNodeInfoE != null) {
            return accessibilityNodeInfoE;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE2 = AbstractC8442vP2.e(this, ":id/search_input", mayaAccessibilityService);
        if (accessibilityNodeInfoE2 != null) {
            return accessibilityNodeInfoE2;
        }
        int iF = mayaAccessibilityService.K().f();
        Iterator it = mayaAccessibilityService.i(C5779lT2.Q).iterator();
        while (it.hasNext()) {
            next = it.next();
            Rect rectD = MayaAccessibilityService.d((AccessibilityNodeInfo) next);
            if (rectD != null && rectD.height() > 0 && rectD.top < iF * 0.3f) {
                return (AccessibilityNodeInfo) next;
            }
        }
        next = null;
        return (AccessibilityNodeInfo) next;
    }

    public final US2 E(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2) {
        Object nu1;
        boolean zBooleanValue;
        boolean zB = AbstractC2894ag3.b(mayaAccessibilityService.J(), k());
        US2 us2 = US2.O;
        if (!zB) {
            return us2;
        }
        String strZ = z(mayaAccessibilityService);
        US2 us3 = US2.P;
        if (strZ != null && !AbstractC8011tn2.o(strZ)) {
            return us3;
        }
        if (B(mayaAccessibilityService).isEmpty()) {
            return h(mayaAccessibilityService) != null ? US2.Q : us2;
        }
        if (!z && AbstractC8442vP2.e(this, ":id/send", mayaAccessibilityService) != null) {
            return us3;
        }
        AccessibilityNodeInfo accessibilityNodeInfoC = C(mayaAccessibilityService, str, z2);
        if (accessibilityNodeInfoC == null) {
            return us2;
        }
        AccessibilityNodeInfo accessibilityNodeInfoZ = Z(mayaAccessibilityService, accessibilityNodeInfoC);
        if (accessibilityNodeInfoZ != null) {
            try {
                accessibilityNodeInfoZ.refresh();
                nu1 = Boolean.valueOf(accessibilityNodeInfoZ.isChecked());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            zBooleanValue = ((Boolean) nu1).booleanValue();
        } else {
            zBooleanValue = false;
        }
        return zBooleanValue ? us3 : us2;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0358  */
    /* JADX WARN: Code duplicated, block: B:113:0x035e  */
    /* JADX WARN: Code duplicated, block: B:115:0x037b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0396 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x03be  */
    /* JADX WARN: Code duplicated, block: B:128:0x03fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:132:0x040e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0413  */
    /* JADX WARN: Code duplicated, block: B:135:0x0417  */
    /* JADX WARN: Code duplicated, block: B:137:0x0437 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0438  */
    /* JADX WARN: Code duplicated, block: B:141:0x0451  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67, types: [int] */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v21, types: [com.getmaya.android.automation.MayaAccessibilityService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [ET2] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [ET2] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r20v4, types: [com.getmaya.android.automation.MayaAccessibilityService] */
    /* JADX WARN: Type inference failed for: r28v4, types: [android.accessibilityservice.AccessibilityService, com.getmaya.android.automation.MayaAccessibilityService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v0, types: [ET2] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24, types: [android.accessibilityservice.AccessibilityService, com.getmaya.android.automation.MayaAccessibilityService] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25, types: [ET2] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.getmaya.android.automation.MayaAccessibilityService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v9, types: [com.getmaya.android.automation.MayaAccessibilityService] */
    /* JADX WARN: Type inference failed for: r9v12, types: [ET2] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x034b -> B:110:0x0356). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x0438 -> B:139:0x0443). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object F(android.net.Uri r31, java.lang.String r32, defpackage.InterfaceC4174fU r33) {
        /*
            Method dump skipped, instruction units count: 1200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.F(android.net.Uri, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0164  */
    /* JADX WARN: Code duplicated, block: B:45:0x017b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0181  */
    /* JADX WARN: Code duplicated, block: B:49:0x0189  */
    /* JADX WARN: Code duplicated, block: B:51:0x018f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0198  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b  */
    /* JADX WARN: Code duplicated, block: B:58:0x019e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x020a  */
    /* JADX WARN: Code duplicated, block: B:86:0x021d  */
    public final Object G(MayaAccessibilityService mayaAccessibilityService, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C6315nT2 c6315nT2;
        ET2 et2;
        String str4;
        Object obj;
        MayaAccessibilityService mayaAccessibilityService2;
        String str5;
        String str6;
        Object nu1;
        int i;
        XU xu;
        MayaAccessibilityService mayaAccessibilityService3;
        String str7;
        ET2 et3;
        String str8;
        String str9;
        String str10;
        int iA;
        String str11;
        String str12;
        String str13;
        ET2 et4;
        String lowerCase;
        String str14;
        AccessibilityNodeInfo accessibilityNodeInfoE;
        Enum enumU;
        ET2 et5;
        String str15;
        EnumC8978xP2 enumC8978xP2;
        if (interfaceC4174fU instanceof C6315nT2) {
            c6315nT2 = (C6315nT2) interfaceC4174fU;
            int i2 = c6315nT2.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6315nT2.Y = i2 - Integer.MIN_VALUE;
            } else {
                c6315nT2 = new C6315nT2(this, interfaceC4174fU);
            }
        } else {
            c6315nT2 = new C6315nT2(this, interfaceC4174fU);
        }
        Object obj2 = c6315nT2.W;
        XU xu2 = XU.O;
        int i3 = c6315nT2.Y;
        UG2 ug2 = UG2.a;
        if (i3 != 0) {
            if (i3 == 1) {
                String str16 = c6315nT2.V;
                String str17 = c6315nT2.U;
                String str18 = (String) c6315nT2.T;
                MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c6315nT2.S;
                ET2 et6 = (ET2) c6315nT2.R;
                Gg3.i(obj2);
                str6 = str16;
                obj = obj2;
                mayaAccessibilityService2 = mayaAccessibilityService4;
                str5 = str17;
                et2 = et6;
                str4 = str18;
            } else if (i3 == 2) {
                str9 = c6315nT2.V;
                str8 = c6315nT2.U;
                str7 = (String) c6315nT2.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) c6315nT2.S;
                et3 = (ET2) c6315nT2.R;
                Gg3.i(obj2);
                i = 4;
                xu = xu2;
                str10 = (String) obj2;
                iA = 0;
                if (str10 != null) {
                    List list = C6967pu1.a;
                    iA = C6967pu1.a(str10, AbstractC6552oM.C(AbstractC6820pM.i(str7, str8)), str7, false, Q50.O);
                }
                if (iA != 1) {
                    if (et3.m(mayaAccessibilityService3)) {
                        accessibilityNodeInfoE = AbstractC8442vP2.e(et3, ":id/entry", mayaAccessibilityService3);
                        if (accessibilityNodeInfoE == null) {
                            accessibilityNodeInfoE = mayaAccessibilityService3.r();
                        }
                        if (accessibilityNodeInfoE != null) {
                            MayaAccessibilityService.Q(accessibilityNodeInfoE, "");
                        }
                    }
                    File file = AbstractC3806e6.a;
                    if (iA != 0) {
                        if (iA != 1) {
                            str14 = "SAME";
                        } else if (iA != 2) {
                            str14 = "ALIAS";
                        } else {
                            if (iA == 3) {
                                throw null;
                            }
                            str14 = "WRONG";
                        }
                        lowerCase = str14.toLowerCase(Locale.ROOT);
                    } else {
                        lowerCase = "no_title";
                    }
                    AbstractC3806e6.c("WA quick backed-out verdict=".concat(lowerCase));
                    try {
                        mayaAccessibilityService3.performGlobalAction(1);
                        return null;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
                str11 = null;
                AbstractC3806e6.c("WA quick hit");
                P42 p42 = P42.a;
                if (str10 != null) {
                    str7 = str10;
                }
                c6315nT2.R = et3;
                c6315nT2.S = mayaAccessibilityService3;
                c6315nT2.T = str9;
                c6315nT2.U = str10;
                c6315nT2.V = null;
                c6315nT2.Y = 3;
                P42.k("wa_text", str7, c6315nT2);
                if (ug2 == xu) {
                    return xu;
                }
                str12 = str10;
                str13 = str9;
                et4 = et3;
                c6315nT2.R = str13;
                c6315nT2.S = str12;
                c6315nT2.T = et4;
                c6315nT2.U = str11;
                c6315nT2.Y = i;
                enumU = et4.U(mayaAccessibilityService3, str13, 4000L, true, c6315nT2);
                if (enumU == xu) {
                    return xu;
                }
                et5 = et4;
                str15 = str13;
                obj2 = enumU;
            } else if (i3 == 3) {
                String str19 = c6315nT2.U;
                String str20 = (String) c6315nT2.T;
                MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) c6315nT2.S;
                ET2 et7 = (ET2) c6315nT2.R;
                Gg3.i(obj2);
                str13 = str20;
                mayaAccessibilityService3 = mayaAccessibilityService5;
                i = 4;
                xu = xu2;
                str12 = str19;
                et4 = et7;
                str11 = null;
                c6315nT2.R = str13;
                c6315nT2.S = str12;
                c6315nT2.T = et4;
                c6315nT2.U = str11;
                c6315nT2.Y = i;
                enumU = et4.U(mayaAccessibilityService3, str13, 4000L, true, c6315nT2);
                if (enumU == xu) {
                    return xu;
                }
                et5 = et4;
                str15 = str13;
                obj2 = enumU;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ET2 et8 = (ET2) c6315nT2.T;
                str12 = (String) c6315nT2.S;
                str15 = (String) c6315nT2.R;
                Gg3.i(obj2);
                et5 = et8;
                i = 4;
            }
            enumC8978xP2 = (EnumC8978xP2) obj2;
            et5.getClass();
            if (enumC8978xP2 == null) {
                return g(et5, enumC8978xP2, null, null, "message", null, null, 54);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C7324rE0.E(str15);
            return new SS2(AbstractC6079mb1.e("Message sent to ", str12, " on WhatsApp."), i, str12);
        }
        Gg3.i(obj2);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C6583oT2 c6583oT2 = new C6583oT2(this, str, null);
        c6315nT2.R = this;
        c6315nT2.S = mayaAccessibilityService;
        c6315nT2.T = str;
        c6315nT2.U = str2;
        c6315nT2.V = str3;
        c6315nT2.Y = 1;
        Object objH = AbstractC5030if3.h(executorC8203uX, c6583oT2, c6315nT2);
        if (objH == xu2) {
            return xu2;
        }
        et2 = this;
        str4 = str;
        obj = objH;
        mayaAccessibilityService2 = mayaAccessibilityService;
        str5 = str2;
        str6 = str3;
        String str21 = (String) obj;
        if (str21 == null) {
            AbstractC3806e6.c("WA quick miss");
            return null;
        }
        try {
            et2.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/" + str21 + "?text=" + Uri.encode(str6))).setPackage(et2.k()).addFlags(335544320));
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(!(nu1 instanceof NU1))) {
            AbstractC3806e6.c("WA quick no-open");
            return null;
        }
        ZS2 zs2 = new ZS2(et2, mayaAccessibilityService2, 14);
        c6315nT2.R = et2;
        c6315nT2.S = mayaAccessibilityService2;
        c6315nT2.T = str4;
        c6315nT2.U = str5;
        c6315nT2.V = str6;
        c6315nT2.Y = 2;
        MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.V;
        ET2 et9 = et2;
        String str22 = str5;
        String str23 = str6;
        String str24 = str4;
        i = 4;
        xu = xu2;
        Object objB0 = mayaAccessibilityService2.b0(5000L, 250L, zs2, c6315nT2);
        if (objB0 == xu) {
            return xu;
        }
        mayaAccessibilityService3 = mayaAccessibilityService2;
        str7 = str24;
        et3 = et9;
        str8 = str22;
        obj2 = objB0;
        str9 = str23;
        str10 = (String) obj2;
        iA = 0;
        if (str10 != null) {
            List list2 = C6967pu1.a;
            iA = C6967pu1.a(str10, AbstractC6552oM.C(AbstractC6820pM.i(str7, str8)), str7, false, Q50.O);
        }
        if (iA != 1) {
            if (et3.m(mayaAccessibilityService3)) {
                accessibilityNodeInfoE = AbstractC8442vP2.e(et3, ":id/entry", mayaAccessibilityService3);
                if (accessibilityNodeInfoE == null) {
                    accessibilityNodeInfoE = mayaAccessibilityService3.r();
                }
                if (accessibilityNodeInfoE != null) {
                    MayaAccessibilityService.Q(accessibilityNodeInfoE, "");
                }
            }
            File file2 = AbstractC3806e6.a;
            if (iA != 0) {
                if (iA != 1) {
                    str14 = "SAME";
                } else if (iA != 2) {
                    str14 = "ALIAS";
                } else {
                    if (iA == 3) {
                        throw null;
                    }
                    str14 = "WRONG";
                }
                lowerCase = str14.toLowerCase(Locale.ROOT);
            } else {
                lowerCase = "no_title";
            }
            AbstractC3806e6.c("WA quick backed-out verdict=".concat(lowerCase));
            mayaAccessibilityService3.performGlobalAction(1);
            return null;
        }
        str11 = null;
        AbstractC3806e6.c("WA quick hit");
        P42 p43 = P42.a;
        if (str10 != null) {
            str7 = str10;
        }
        c6315nT2.R = et3;
        c6315nT2.S = mayaAccessibilityService3;
        c6315nT2.T = str9;
        c6315nT2.U = str10;
        c6315nT2.V = null;
        c6315nT2.Y = 3;
        P42.k("wa_text", str7, c6315nT2);
        if (ug2 == xu) {
            return xu;
        }
        str12 = str10;
        str13 = str9;
        et4 = et3;
        c6315nT2.R = str13;
        c6315nT2.S = str12;
        c6315nT2.T = et4;
        c6315nT2.U = str11;
        c6315nT2.Y = i;
        enumU = et4.U(mayaAccessibilityService3, str13, 4000L, true, c6315nT2);
        if (enumU == xu) {
            return xu;
        }
        et5 = et4;
        str15 = str13;
        obj2 = enumU;
        enumC8978xP2 = (EnumC8978xP2) obj2;
        et5.getClass();
        if (enumC8978xP2 == null) {
            return g(et5, enumC8978xP2, null, null, "message", null, null, 54);
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
        C7324rE0.E(str15);
        return new SS2(AbstractC6079mb1.e("Message sent to ", str12, " on WhatsApp."), i, str12);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object H(String str, InterfaceC4174fU interfaceC4174fU) {
        C6851pT2 c6851pT2;
        String str2;
        Object objA;
        ET2 et2;
        ET2 et3;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        TS2 ts2;
        SS2 ss2;
        String str4;
        ET2 et4;
        String str5;
        if (interfaceC4174fU instanceof C6851pT2) {
            c6851pT2 = (C6851pT2) interfaceC4174fU;
            int i = c6851pT2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6851pT2.W = i - Integer.MIN_VALUE;
            } else {
                c6851pT2 = new C6851pT2(this, interfaceC4174fU);
            }
        } else {
            c6851pT2 = new C6851pT2(this, interfaceC4174fU);
        }
        Object obj = c6851pT2.U;
        XU xu = XU.O;
        int i2 = c6851pT2.W;
        EnumC8710wP2 enumC8710wP2 = EnumC8710wP2.R;
        if (i2 != 0) {
            if (i2 == 1) {
                String str6 = (String) c6851pT2.S;
                ET2 et5 = c6851pT2.R;
                Gg3.i(obj);
                et2 = et5;
                objA = obj;
                str2 = str6;
            } else if (i2 == 2) {
                MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) c6851pT2.T;
                String str7 = (String) c6851pT2.S;
                et3 = c6851pT2.R;
                Gg3.i(obj);
                mayaAccessibilityService = mayaAccessibilityService2;
                str3 = str7;
                ts2 = (TS2) obj;
                if (ts2 instanceof RS2) {
                    return ts2;
                }
                if (ts2 instanceof SS2) {
                    ss2 = (SS2) ts2;
                } else {
                    ss2 = null;
                }
                if (ss2 != null && (str5 = ss2.b) != null) {
                    str3 = str5;
                }
                c6851pT2.R = et3;
                c6851pT2.S = mayaAccessibilityService;
                c6851pT2.T = str3;
                c6851pT2.W = 3;
                if (R03.b(600L, c6851pT2) == xu) {
                    return xu;
                }
                str4 = str3;
                et4 = et3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str8 = (String) c6851pT2.T;
                mayaAccessibilityService = (MayaAccessibilityService) c6851pT2.S;
                ET2 et6 = c6851pT2.R;
                Gg3.i(obj);
                et4 = et6;
                str4 = str8;
            }
            String str9 = mayaAccessibilityService.F().a;
            return AbstractC8011tn2.o(str9) ? g(et4, EnumC8978xP2.READ_NOTHING, enumC8710wP2, str4, null, null, null, 56) : new SS2(AbstractC1258Mc0.j("Recent messages in chat with ", str4, ":\n", AbstractC6552oM.Q(AbstractC6552oM.m0(30, AbstractC5868ln2.S(str9)), "\n", null, null, null, 62)), 4, str4);
        }
        Gg3.i(obj);
        c6851pT2.R = this;
        str2 = str;
        c6851pT2.S = str2;
        c6851pT2.W = 1;
        objA = C3775e.a.a(2500L, c6851pT2);
        if (objA == xu) {
            return xu;
        }
        et2 = this;
        MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService3 == null) {
            et2.getClass();
            return X();
        }
        c6851pT2.R = et2;
        c6851pT2.S = str2;
        c6851pT2.T = mayaAccessibilityService3;
        c6851pT2.W = 2;
        Object objU = u(et2, mayaAccessibilityService3, str2, false, null, enumC8710wP2, c6851pT2, 28);
        if (objU == xu) {
            return xu;
        }
        et3 = et2;
        mayaAccessibilityService = mayaAccessibilityService3;
        str3 = str2;
        obj = objU;
        ts2 = (TS2) obj;
        if (ts2 instanceof RS2) {
            return ts2;
        }
        if (ts2 instanceof SS2) {
            ss2 = (SS2) ts2;
        } else {
            ss2 = null;
        }
        if (ss2 != null) {
            str3 = str5;
        }
        c6851pT2.R = et3;
        c6851pT2.S = mayaAccessibilityService;
        c6851pT2.T = str3;
        c6851pT2.W = 3;
        if (R03.b(600L, c6851pT2) == xu) {
            return xu;
        }
        str4 = str3;
        et4 = et3;
        String str10 = mayaAccessibilityService.F().a;
        if (AbstractC8011tn2.o(str10)) {
        }
    }

    public final AccessibilityNodeInfo I(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        Object next;
        String string;
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/menuitem_search", mayaAccessibilityService);
        if (accessibilityNodeInfoE != null) {
            return accessibilityNodeInfoE;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE2 = AbstractC8442vP2.e(this, ":id/my_search_bar_text_view", mayaAccessibilityService);
        if (accessibilityNodeInfoE2 != null) {
            return accessibilityNodeInfoE2;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE3 = AbstractC8442vP2.e(this, ":id/search_bar", mayaAccessibilityService);
        if (accessibilityNodeInfoE3 != null) {
            return accessibilityNodeInfoE3;
        }
        AccessibilityNodeInfo accessibilityNodeInfoO = mayaAccessibilityService.o("Search");
        if (accessibilityNodeInfoO != null) {
            return accessibilityNodeInfoO;
        }
        int iF = mayaAccessibilityService.K().f();
        Iterator it = mayaAccessibilityService.m("Search").iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
            if (!accessibilityNodeInfo.isEditable()) {
                CharSequence text = accessibilityNodeInfo.getText();
                String string2 = (text == null || (string = text.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString();
                if (string2 == null) {
                    string2 = "";
                }
                boolean z = true;
                if (!AbstractC8011tn2.u(string2, "Search", true) && !AbstractC8011tn2.u(string2, "Ask Meta AI", true)) {
                    z = false;
                }
                Rect rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                if (z && rectD != null && rectD.height() > 0 && rectD.top < iF * 0.3f) {
                    break;
                }
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo2 != null) {
            return accessibilityNodeInfo2;
        }
        for (Object obj2 : mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 10))) {
            Rect rectD2 = MayaAccessibilityService.d((AccessibilityNodeInfo) obj2);
            if (rectD2 != null && rectD2.height() > 0 && rectD2.top < iF * 0.3f) {
                obj = obj2;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    public final AccessibilityNodeInfo J(MayaAccessibilityService mayaAccessibilityService) {
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/search_input", mayaAccessibilityService);
        if (accessibilityNodeInfoE != null) {
            return accessibilityNodeInfoE;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE2 = AbstractC8442vP2.e(this, ":id/search_src_text", mayaAccessibilityService);
        return accessibilityNodeInfoE2 == null ? mayaAccessibilityService.r() : accessibilityNodeInfoE2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:34:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:46:0x0152 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0153  */
    /* JADX WARN: Code duplicated, block: B:50:0x0162  */
    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x018c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0196  */
    /* JADX WARN: Code duplicated, block: B:61:0x019e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0206 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x020b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0216  */
    /* JADX WARN: Code duplicated, block: B:87:0x0223  */
    /* JADX WARN: Code duplicated, block: B:90:0x024b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x025b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0249 -> B:91:0x024c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:61:0x019e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum K(com.getmaya.android.automation.MayaAccessibilityService r25, java.lang.String r26, boolean r27, boolean r28, defpackage.InterfaceC4174fU r29) {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.K(com.getmaya.android.automation.MayaAccessibilityService, java.lang.String, boolean, boolean, fU):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0114  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x013a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    /* JADX WARN: Code duplicated, block: B:78:0x014c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0172  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:90:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x019d  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x019d -> B:92:0x019f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:37:0x00c0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object L(com.getmaya.android.automation.MayaAccessibilityService r17, defpackage.InterfaceC4174fU r18) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.L(com.getmaya.android.automation.MayaAccessibilityService, fU):java.lang.Object");
    }

    public final AccessibilityNodeInfo N(MayaAccessibilityService mayaAccessibilityService) {
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/send", mayaAccessibilityService);
        if (accessibilityNodeInfoE != null && !o(accessibilityNodeInfoE)) {
            return accessibilityNodeInfoE;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE2 = AbstractC8442vP2.e(this, ":id/send_container", mayaAccessibilityService);
        if (accessibilityNodeInfoE2 != null && !o(accessibilityNodeInfoE2) && !l(this, accessibilityNodeInfoE2, 0)) {
            return accessibilityNodeInfoE2;
        }
        AccessibilityNodeInfo accessibilityNodeInfoO = mayaAccessibilityService.o("Send");
        if (accessibilityNodeInfoO == null || o(accessibilityNodeInfoO)) {
            return null;
        }
        return accessibilityNodeInfoO;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:209:0x0a27 A[LOOP:0: B:204:0x0a0f->B:209:0x0a27, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:479:0x0a25 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v109 */
    /* JADX WARN: Type inference failed for: r12v110 */
    /* JADX WARN: Type inference failed for: r12v123 */
    /* JADX WARN: Type inference failed for: r12v124 */
    /* JADX WARN: Type inference failed for: r12v125 */
    /* JADX WARN: Type inference failed for: r12v126 */
    /* JADX WARN: Type inference failed for: r12v130 */
    /* JADX WARN: Type inference failed for: r12v131 */
    /* JADX WARN: Type inference failed for: r12v132 */
    /* JADX WARN: Type inference failed for: r12v83 */
    /* JADX WARN: Type inference failed for: r12v87 */
    /* JADX WARN: Type inference failed for: r12v90, types: [int] */
    /* JADX WARN: Type inference failed for: r12v93 */
    /* JADX WARN: Type inference failed for: r12v95 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116, types: [int] */
    /* JADX WARN: Type inference failed for: r1v180 */
    /* JADX WARN: Type inference failed for: r29v21 */
    /* JADX WARN: Type inference failed for: r2v221 */
    /* JADX WARN: Type inference failed for: r2v222 */
    /* JADX WARN: Type inference failed for: r2v231 */
    /* JADX WARN: Type inference failed for: r3v114, types: [int] */
    /* JADX WARN: Type inference failed for: r3v117 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v119 */
    /* JADX WARN: Type inference failed for: r3v127 */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v130 */
    /* JADX WARN: Type inference failed for: r3v131 */
    /* JADX WARN: Type inference failed for: r3v132 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r42v23 */
    /* JADX WARN: Type inference failed for: r42v24 */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v104 */
    /* JADX WARN: Type inference failed for: r4v107 */
    /* JADX WARN: Type inference failed for: r4v116 */
    /* JADX WARN: Type inference failed for: r4v117 */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v88 */
    /* JADX WARN: Type inference failed for: r4v90, types: [int] */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Type inference failed for: r4v95 */
    /* JADX WARN: Type inference failed for: r4v97 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:221:0x0a84 -> B:222:0x0a86). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:309:0x0ce9 -> B:389:0x0f9f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:326:0x0d55 -> B:327:0x0d65). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:366:0x0ee0 -> B:367:0x0eee). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object O(java.lang.String r42, android.net.Uri r43, java.lang.String r44, java.lang.String r45, boolean r46, defpackage.InterfaceC4174fU r47) {
        /*
            Method dump skipped, instruction units count: 4698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.O(java.lang.String, android.net.Uri, java.lang.String, java.lang.String, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:126:0x035c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0375  */
    /* JADX WARN: Code duplicated, block: B:130:0x0395 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x0396  */
    /* JADX WARN: Code duplicated, block: B:134:0x039e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0482 A[LOOP:0: B:156:0x047c->B:158:0x0482, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x0494  */
    /* JADX WARN: Code duplicated, block: B:163:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:178:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0114  */
    /* JADX WARN: Code duplicated, block: B:29:0x011c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0122  */
    /* JADX WARN: Code duplicated, block: B:33:0x0137  */
    /* JADX WARN: Code duplicated, block: B:36:0x0147  */
    /* JADX WARN: Code duplicated, block: B:38:0x0151  */
    /* JADX WARN: Code duplicated, block: B:42:0x0157  */
    /* JADX WARN: Code duplicated, block: B:45:0x015e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0189 A[PHI: r1
  0x0189: PHI (r1v12 java.lang.Object) = (r1v9 java.lang.Object), (r1v1 java.lang.Object) binds: [B:51:0x0186, B:19:0x00cc] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x018c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0194  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0209  */
    /* JADX WARN: Code duplicated, block: B:79:0x0253 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0254  */
    /* JADX WARN: Code duplicated, block: B:83:0x0264  */
    /* JADX WARN: Code duplicated, block: B:85:0x026b  */
    /* JADX WARN: Code duplicated, block: B:86:0x026d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0283  */
    /* JADX WARN: Code duplicated, block: B:93:0x028e  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:98:0x02af  */
    public final Object Q(String str, String str2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C8458vT2 c8458vT2;
        boolean z3;
        ET2 et2;
        String str3;
        String str4;
        boolean z4;
        MayaAccessibilityService mayaAccessibilityService;
        String string;
        int i;
        int i2;
        Object objH;
        MayaAccessibilityService mayaAccessibilityService2;
        ET2 et3;
        String str5;
        MayaAccessibilityService mayaAccessibilityService3;
        boolean z5;
        boolean z6;
        String str6;
        ET2 et4;
        String str7;
        int i3;
        char cCharAt;
        String str8;
        String str9;
        MayaAccessibilityService mayaAccessibilityService4;
        boolean z7;
        String str10;
        boolean z8;
        String str11;
        String str12;
        MayaAccessibilityService mayaAccessibilityService5;
        boolean z9;
        MayaAccessibilityService mayaAccessibilityService6;
        String str13;
        String str14;
        Object objU;
        boolean z10;
        boolean z11;
        String str15;
        MayaAccessibilityService mayaAccessibilityService7;
        ET2 et5;
        String str16;
        TS2 ts2;
        TS2 ts3;
        String str17;
        String str18;
        String str19;
        ET2 et6;
        KS ks;
        MayaAccessibilityService mayaAccessibilityService8;
        String str20;
        String str21;
        Object objE0;
        TS2 ts4;
        TS2 ts5;
        SS2 ss2;
        String str22;
        String strC0;
        KS ks2;
        ET2 et7;
        TS2 ts6;
        String str23;
        ArrayList arrayList;
        Iterator it;
        if (interfaceC4174fU instanceof C8458vT2) {
            c8458vT2 = (C8458vT2) interfaceC4174fU;
            int i4 = c8458vT2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8458vT2.b0 = i4 - Integer.MIN_VALUE;
            } else {
                c8458vT2 = new C8458vT2(this, interfaceC4174fU);
            }
        } else {
            c8458vT2 = new C8458vT2(this, interfaceC4174fU);
        }
        Object objR = c8458vT2.Z;
        XU xu = XU.O;
        switch (c8458vT2.b0) {
            case 0:
                Gg3.i(objR);
                c8458vT2.R = this;
                c8458vT2.S = str;
                c8458vT2.T = str2;
                z3 = z;
                c8458vT2.X = z3;
                c8458vT2.Y = z2;
                c8458vT2.b0 = 1;
                Object objA = C3775e.a.a(2500L, c8458vT2);
                if (objA == xu) {
                    return xu;
                }
                et2 = this;
                str3 = str;
                objR = objA;
                str4 = str2;
                z4 = z2;
                mayaAccessibilityService = (MayaAccessibilityService) objR;
                if (mayaAccessibilityService == null) {
                    et2.getClass();
                    return X();
                }
                if (!et2.p()) {
                    return g(et2, EnumC8978xP2.NOT_INSTALLED, null, null, null, null, null, 62);
                }
                string = AbstractC5868ln2.s0(str3).toString();
                i2 = 0;
                for (i = 0; i < string.length(); i++) {
                    if (Character.isDigit(string.charAt(i))) {
                        i2++;
                    }
                }
                if (i2 >= 7) {
                    i3 = 0;
                    while (true) {
                        if (i3 < string.length()) {
                            c8458vT2.R = null;
                            c8458vT2.S = null;
                            c8458vT2.T = null;
                            c8458vT2.b0 = 2;
                            objR = et2.R(str3, str4, "", "", c8458vT2);
                            if (objR == xu) {
                                return xu;
                            }
                            return objR;
                        }
                        cCharAt = string.charAt(i3);
                        if (!Character.isDigit(cCharAt) || AbstractC5868ln2.y("+-() .", cCharAt)) {
                            i3++;
                        }
                    }
                }
                if (z3) {
                    mayaAccessibilityService3 = mayaAccessibilityService;
                    z5 = z4;
                    z6 = z3;
                    str6 = str4;
                    et4 = et2;
                    str7 = null;
                    str5 = str3;
                } else {
                    c8458vT2.R = et2;
                    c8458vT2.S = str3;
                    c8458vT2.T = str4;
                    c8458vT2.U = mayaAccessibilityService;
                    c8458vT2.X = z3;
                    c8458vT2.Y = z4;
                    c8458vT2.b0 = 3;
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7119qT2(et2, str3, null), c8458vT2);
                    if (objH == xu) {
                        return xu;
                    }
                    String str24 = str3;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    objR = objH;
                    et3 = et2;
                    str5 = str24;
                    str7 = (String) objR;
                    z5 = z4;
                    z6 = z3;
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    et4 = et3;
                    str6 = str4;
                }
                if (z6 && !z5 && et4.k().equals("com.whatsapp")) {
                    String str25 = str7 == null ? str5 : str7;
                    c8458vT2.R = et4;
                    c8458vT2.S = str5;
                    c8458vT2.T = str6;
                    c8458vT2.U = mayaAccessibilityService3;
                    c8458vT2.V = str7;
                    c8458vT2.X = z6;
                    c8458vT2.Y = z5;
                    c8458vT2.b0 = 4;
                    String str26 = str5;
                    String str27 = str6;
                    MayaAccessibilityService mayaAccessibilityService9 = mayaAccessibilityService3;
                    Object objG = et4.G(mayaAccessibilityService3, str25, str5, str6, c8458vT2);
                    if (objG == xu) {
                        return xu;
                    }
                    z8 = z6;
                    str8 = str7;
                    str11 = str26;
                    str12 = str27;
                    mayaAccessibilityService5 = mayaAccessibilityService9;
                    z9 = z5;
                    objR = objG;
                    ts2 = (TS2) objR;
                    if (ts2 != null) {
                        return ts2;
                    }
                    z5 = z9;
                    z7 = z8;
                    str10 = str11;
                    str9 = str12;
                    mayaAccessibilityService4 = mayaAccessibilityService5;
                } else {
                    MayaAccessibilityService mayaAccessibilityService10 = mayaAccessibilityService3;
                    str8 = str7;
                    str9 = str6;
                    mayaAccessibilityService4 = mayaAccessibilityService10;
                    z7 = z6;
                    str10 = str5;
                }
                C50 c50 = new C50(str8);
                c8458vT2.R = et4;
                c8458vT2.S = str10;
                c8458vT2.T = str9;
                c8458vT2.U = mayaAccessibilityService4;
                c8458vT2.V = null;
                c8458vT2.X = z7;
                c8458vT2.Y = z5;
                c8458vT2.b0 = 5;
                mayaAccessibilityService6 = mayaAccessibilityService4;
                str13 = str9;
                str14 = str10;
                objU = u(et4, mayaAccessibilityService4, str10, z7, c50, null, c8458vT2, 32);
                if (objU == xu) {
                    return xu;
                }
                z10 = z5;
                objR = objU;
                z11 = z7;
                str15 = str14;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                et5 = et4;
                str16 = str13;
                ts3 = (TS2) objR;
                if (ts3 instanceof SS2) {
                    str20 = ((SS2) ts3).b;
                    if (str20 == null) {
                        str21 = str15;
                    } else {
                        str21 = str20;
                    }
                    c8458vT2.R = ts3;
                    c8458vT2.S = null;
                    c8458vT2.T = null;
                    c8458vT2.U = null;
                    c8458vT2.b0 = 6;
                    objE0 = et5.e0(c8458vT2, mayaAccessibilityService7, str21, str16, z10);
                    if (objE0 == xu) {
                        return xu;
                    }
                    ts4 = ts3;
                    objR = objE0;
                    ts5 = (TS2) objR;
                    return (!(ts5 instanceof SS2) || (str22 = (ss2 = (SS2) ts4).c) == null) ? ts5 : new SS2(AbstractC6079mb1.f("Message bhej diya — WhatsApp me '", str22, "' ki chat '", ss2.b, "' naam se hai (ek hi insaan, do naam se saved), usi me gaya. User ko ye naam bata do."), ((SS2) ts5).b, ss2.c);
                }
                if (!z11 || !(ts3 instanceof RS2) || !((RS2) ts3).c) {
                    return ts3;
                }
                try {
                    mayaAccessibilityService7.performGlobalAction(1);
                    break;
                } catch (Throwable unused) {
                }
                KS ksL = AbstractC6652oi3.l(et5.a, str15);
                if (!(ksL instanceof HS)) {
                    if (ksL instanceof GS) {
                        List list = ((GS) ksL).a;
                        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((FS) it2.next()).a);
                        }
                        C8719wS.a(arrayList2);
                        return new RS2(AbstractC6079mb1.f("WhatsApp search me '", str15, "' naam NAHI mila, kuch bheja NAHI. Contacts me ye mile: ", AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62), ". User se poochho kisko bhejna hai, phir whatsapp_send_message usi exact naam se dobara bulao."), true, false, false, null, null, 60);
                    }
                    if (!ksL.equals(JS.a)) {
                        return new RS2(AbstractC6079mb1.e("WhatsApp me '", str15, "' naam NAHI mila, contacts me bhi nahi — kuch bheja NAHI. User se sahi naam ya number poochho."), true, false, false, null, null, 60);
                    }
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C8726wT2 c8726wT2 = new C8726wT2(et5, str15, null);
                    c8458vT2.R = str15;
                    c8458vT2.S = null;
                    c8458vT2.T = null;
                    c8458vT2.U = null;
                    c8458vT2.b0 = 9;
                    objR = AbstractC5030if3.h(executorC8203uX, c8726wT2, c8458vT2);
                    if (objR == xu) {
                        return xu;
                    }
                    str17 = str15;
                    Iterable iterable = (Iterable) objR;
                    arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FS) it.next()).a);
                    }
                    if (arrayList.isEmpty()) {
                        return new RS2(AbstractC6079mb1.e(str23, str17, "' naam NAHI mila, contacts me bhi nahi — kuch bheja NAHI. User se sahi naam ya number poochho."), true, false, false, null, null, 60);
                    }
                    C8719wS.a(arrayList);
                    return new RS2(NK.h(AbstractC0094Ax.n(str23, str17, "' naam NAHI mila, contacts me bhi pakka nahi, kuch bheja NAHI. Milte-julte saved naam: ", AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ". User se poochho: \""), AbstractC6552oM.Q(arrayList, " ya ", null, null, C5779lT2.R, 30), " ko bhejun?\" Jis naam pe haan bole, whatsapp_send_message usi exact naam se dobara bulao; warna sahi naam ya number poochho."), true, false, false, null, null, 60);
                }
                List list2 = C8719wS.a;
                HS hs = (HS) ksL;
                String str28 = hs.a.a;
                if (System.currentTimeMillis() - C8719wS.b <= 120000) {
                    String string2 = AbstractC5868ln2.s0(str15).toString();
                    List list3 = C8719wS.a;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                String str29 = (String) it3.next();
                                if (AbstractC8011tn2.n(str29, str28) && AbstractC8011tn2.n(str29, string2)) {
                                    String str30 = hs.a.b;
                                    c8458vT2.R = et5;
                                    c8458vT2.S = str16;
                                    c8458vT2.T = mayaAccessibilityService7;
                                    c8458vT2.U = ksL;
                                    c8458vT2.V = et5;
                                    c8458vT2.W = str30;
                                    c8458vT2.b0 = 7;
                                    C3809e62 c3809e62 = S72.g;
                                    Object objD = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(c3809e62, c3809e62.d(et5.a).a).P).d(), 10), c8458vT2);
                                    if (objD == xu) {
                                        return xu;
                                    }
                                    str18 = str16;
                                    str19 = str30;
                                    et6 = et5;
                                    ks = ksL;
                                    objR = objD;
                                    mayaAccessibilityService8 = mayaAccessibilityService7;
                                }
                            }
                        }
                        et5.getClass();
                        strC0 = c0(str19, (String) objR);
                        if (strC0 == null) {
                            return g(et6, EnumC8978xP2.BAD_NUMBER, null, ((HS) ks).a.a, null, null, null, 58);
                        }
                        String str31 = ((HS) ks).a.a;
                        c8458vT2.R = et6;
                        c8458vT2.S = ks;
                        c8458vT2.T = null;
                        c8458vT2.U = null;
                        c8458vT2.V = null;
                        c8458vT2.W = null;
                        c8458vT2.b0 = 8;
                        objR = et6.V(mayaAccessibilityService8, strC0, str18, str31, c8458vT2);
                        if (objR == xu) {
                            return xu;
                        }
                        ks2 = ks;
                        et7 = et6;
                        ts6 = (TS2) objR;
                        return ((ts6 instanceof RS2) || !AbstractC6552oM.B(c, ((RS2) ts6).f)) ? ts6 : g(et7, EnumC8978xP2.NO_WHATSAPP_CHAT, null, ((HS) ks2).a.a, null, null, null, 58);
                    }
                }
                List list4 = C8719wS.a;
                C8719wS.a(Collections.singletonList(hs.a.a));
                String str32 = hs.a.a;
                StringBuilder sbN = AbstractC0094Ax.n("WhatsApp search me '", str15, "' naam NAHI mila, kuch bheja NAHI. Contacts me '", str32, "' hai. User se poochho: \"'");
                AbstractC0707Gu0.p(sbN, str15, "' naam nahi mila — kya '", str32, "' ko bhejun?\" Haan bole to whatsapp_send_message dobara name='");
                return new RS2(NK.h(sbN, str32, "' ke saath bulao."), true, false, false, null, null, 60);
            case 1:
                z4 = c8458vT2.Y;
                z3 = c8458vT2.X;
                String str33 = (String) c8458vT2.T;
                String str34 = (String) c8458vT2.S;
                et2 = (ET2) c8458vT2.R;
                Gg3.i(objR);
                str4 = str33;
                str3 = str34;
                mayaAccessibilityService = (MayaAccessibilityService) objR;
                if (mayaAccessibilityService == null) {
                    et2.getClass();
                    return X();
                }
                if (!et2.p()) {
                    return g(et2, EnumC8978xP2.NOT_INSTALLED, null, null, null, null, null, 62);
                }
                string = AbstractC5868ln2.s0(str3).toString();
                i2 = 0;
                while (i < string.length()) {
                    if (Character.isDigit(string.charAt(i))) {
                        i2++;
                    }
                }
                if (i2 >= 7) {
                    i3 = 0;
                    while (true) {
                        if (i3 < string.length()) {
                            c8458vT2.R = null;
                            c8458vT2.S = null;
                            c8458vT2.T = null;
                            c8458vT2.b0 = 2;
                            objR = et2.R(str3, str4, "", "", c8458vT2);
                            if (objR == xu) {
                                return xu;
                            }
                            return objR;
                        }
                        cCharAt = string.charAt(i3);
                        if (!Character.isDigit(cCharAt)) {
                        }
                        i3++;
                    }
                }
                if (z3) {
                    mayaAccessibilityService3 = mayaAccessibilityService;
                    z5 = z4;
                    z6 = z3;
                    str6 = str4;
                    et4 = et2;
                    str7 = null;
                    str5 = str3;
                } else {
                    c8458vT2.R = et2;
                    c8458vT2.S = str3;
                    c8458vT2.T = str4;
                    c8458vT2.U = mayaAccessibilityService;
                    c8458vT2.X = z3;
                    c8458vT2.Y = z4;
                    c8458vT2.b0 = 3;
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7119qT2(et2, str3, null), c8458vT2);
                    if (objH == xu) {
                        return xu;
                    }
                    String str210 = str3;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    objR = objH;
                    et3 = et2;
                    str5 = str210;
                    str7 = (String) objR;
                    z5 = z4;
                    z6 = z3;
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    et4 = et3;
                    str6 = str4;
                }
                if (z6) {
                }
                MayaAccessibilityService mayaAccessibilityService11 = mayaAccessibilityService3;
                str8 = str7;
                str9 = str6;
                mayaAccessibilityService4 = mayaAccessibilityService11;
                z7 = z6;
                str10 = str5;
                C50 c51 = new C50(str8);
                c8458vT2.R = et4;
                c8458vT2.S = str10;
                c8458vT2.T = str9;
                c8458vT2.U = mayaAccessibilityService4;
                c8458vT2.V = null;
                c8458vT2.X = z7;
                c8458vT2.Y = z5;
                c8458vT2.b0 = 5;
                mayaAccessibilityService6 = mayaAccessibilityService4;
                str13 = str9;
                str14 = str10;
                objU = u(et4, mayaAccessibilityService4, str10, z7, c51, null, c8458vT2, 32);
                if (objU == xu) {
                    return xu;
                }
                z10 = z5;
                objR = objU;
                z11 = z7;
                str15 = str14;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                et5 = et4;
                str16 = str13;
                ts3 = (TS2) objR;
                if (ts3 instanceof SS2) {
                    if (!z11) {
                        return ts3;
                    }
                    return ts3;
                }
                str20 = ((SS2) ts3).b;
                if (str20 == null) {
                    str21 = str15;
                } else {
                    str21 = str20;
                }
                c8458vT2.R = ts3;
                c8458vT2.S = null;
                c8458vT2.T = null;
                c8458vT2.U = null;
                c8458vT2.b0 = 6;
                objE0 = et5.e0(c8458vT2, mayaAccessibilityService7, str21, str16, z10);
                if (objE0 == xu) {
                    return xu;
                }
                ts4 = ts3;
                objR = objE0;
                ts5 = (TS2) objR;
                if (ts5 instanceof SS2) {
                    return ts5;
                }
            case 2:
                Gg3.i(objR);
                return objR;
            case 3:
                z4 = c8458vT2.Y;
                z3 = c8458vT2.X;
                mayaAccessibilityService2 = (MayaAccessibilityService) c8458vT2.U;
                str4 = (String) c8458vT2.T;
                str5 = (String) c8458vT2.S;
                et3 = (ET2) c8458vT2.R;
                Gg3.i(objR);
                str7 = (String) objR;
                z5 = z4;
                z6 = z3;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                et4 = et3;
                str6 = str4;
                if (z6) {
                }
                MayaAccessibilityService mayaAccessibilityService12 = mayaAccessibilityService3;
                str8 = str7;
                str9 = str6;
                mayaAccessibilityService4 = mayaAccessibilityService12;
                z7 = z6;
                str10 = str5;
                C50 c52 = new C50(str8);
                c8458vT2.R = et4;
                c8458vT2.S = str10;
                c8458vT2.T = str9;
                c8458vT2.U = mayaAccessibilityService4;
                c8458vT2.V = null;
                c8458vT2.X = z7;
                c8458vT2.Y = z5;
                c8458vT2.b0 = 5;
                mayaAccessibilityService6 = mayaAccessibilityService4;
                str13 = str9;
                str14 = str10;
                objU = u(et4, mayaAccessibilityService4, str10, z7, c52, null, c8458vT2, 32);
                if (objU == xu) {
                    return xu;
                }
                z10 = z5;
                objR = objU;
                z11 = z7;
                str15 = str14;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                et5 = et4;
                str16 = str13;
                ts3 = (TS2) objR;
                if (ts3 instanceof SS2) {
                    if (!z11) {
                        return ts3;
                    }
                    return ts3;
                }
                str20 = ((SS2) ts3).b;
                if (str20 == null) {
                    str21 = str15;
                } else {
                    str21 = str20;
                }
                c8458vT2.R = ts3;
                c8458vT2.S = null;
                c8458vT2.T = null;
                c8458vT2.U = null;
                c8458vT2.b0 = 6;
                objE0 = et5.e0(c8458vT2, mayaAccessibilityService7, str21, str16, z10);
                if (objE0 == xu) {
                    return xu;
                }
                ts4 = ts3;
                objR = objE0;
                ts5 = (TS2) objR;
                if (ts5 instanceof SS2) {
                    return ts5;
                }
            case 4:
                z9 = c8458vT2.Y;
                z8 = c8458vT2.X;
                str8 = (String) c8458vT2.V;
                mayaAccessibilityService5 = (MayaAccessibilityService) c8458vT2.U;
                str12 = (String) c8458vT2.T;
                str11 = (String) c8458vT2.S;
                et4 = (ET2) c8458vT2.R;
                Gg3.i(objR);
                ts2 = (TS2) objR;
                if (ts2 != null) {
                    return ts2;
                }
                z5 = z9;
                z7 = z8;
                str10 = str11;
                str9 = str12;
                mayaAccessibilityService4 = mayaAccessibilityService5;
                C50 c53 = new C50(str8);
                c8458vT2.R = et4;
                c8458vT2.S = str10;
                c8458vT2.T = str9;
                c8458vT2.U = mayaAccessibilityService4;
                c8458vT2.V = null;
                c8458vT2.X = z7;
                c8458vT2.Y = z5;
                c8458vT2.b0 = 5;
                mayaAccessibilityService6 = mayaAccessibilityService4;
                str13 = str9;
                str14 = str10;
                objU = u(et4, mayaAccessibilityService4, str10, z7, c53, null, c8458vT2, 32);
                if (objU == xu) {
                    return xu;
                }
                z10 = z5;
                objR = objU;
                z11 = z7;
                str15 = str14;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                et5 = et4;
                str16 = str13;
                ts3 = (TS2) objR;
                if (ts3 instanceof SS2) {
                    if (!z11) {
                        return ts3;
                    }
                    return ts3;
                }
                str20 = ((SS2) ts3).b;
                if (str20 == null) {
                    str21 = str15;
                } else {
                    str21 = str20;
                }
                c8458vT2.R = ts3;
                c8458vT2.S = null;
                c8458vT2.T = null;
                c8458vT2.U = null;
                c8458vT2.b0 = 6;
                objE0 = et5.e0(c8458vT2, mayaAccessibilityService7, str21, str16, z10);
                if (objE0 == xu) {
                    return xu;
                }
                ts4 = ts3;
                objR = objE0;
                ts5 = (TS2) objR;
                if (ts5 instanceof SS2) {
                    return ts5;
                }
            case 5:
                boolean z12 = c8458vT2.Y;
                z11 = c8458vT2.X;
                mayaAccessibilityService7 = (MayaAccessibilityService) c8458vT2.U;
                String str35 = (String) c8458vT2.T;
                str15 = (String) c8458vT2.S;
                ET2 et8 = (ET2) c8458vT2.R;
                Gg3.i(objR);
                str16 = str35;
                z10 = z12;
                et5 = et8;
                ts3 = (TS2) objR;
                if (ts3 instanceof SS2) {
                    if (!z11) {
                        return ts3;
                    }
                    return ts3;
                }
                str20 = ((SS2) ts3).b;
                if (str20 == null) {
                    str21 = str15;
                } else {
                    str21 = str20;
                }
                c8458vT2.R = ts3;
                c8458vT2.S = null;
                c8458vT2.T = null;
                c8458vT2.U = null;
                c8458vT2.b0 = 6;
                objE0 = et5.e0(c8458vT2, mayaAccessibilityService7, str21, str16, z10);
                if (objE0 == xu) {
                    return xu;
                }
                ts4 = ts3;
                objR = objE0;
                ts5 = (TS2) objR;
                if (ts5 instanceof SS2) {
                    return ts5;
                }
            case 6:
                ts4 = (TS2) c8458vT2.R;
                Gg3.i(objR);
                ts5 = (TS2) objR;
                if (ts5 instanceof SS2) {
                    return ts5;
                }
            case 7:
                str19 = c8458vT2.W;
                ET2 et9 = (ET2) c8458vT2.V;
                KS ks3 = (KS) c8458vT2.U;
                mayaAccessibilityService8 = (MayaAccessibilityService) c8458vT2.T;
                String str36 = (String) c8458vT2.S;
                ET2 et10 = (ET2) c8458vT2.R;
                Gg3.i(objR);
                et6 = et10;
                str18 = str36;
                et5 = et9;
                ks = ks3;
                et5.getClass();
                strC0 = c0(str19, (String) objR);
                if (strC0 == null) {
                    return g(et6, EnumC8978xP2.BAD_NUMBER, null, ((HS) ks).a.a, null, null, null, 58);
                }
                String str37 = ((HS) ks).a.a;
                c8458vT2.R = et6;
                c8458vT2.S = ks;
                c8458vT2.T = null;
                c8458vT2.U = null;
                c8458vT2.V = null;
                c8458vT2.W = null;
                c8458vT2.b0 = 8;
                objR = et6.V(mayaAccessibilityService8, strC0, str18, str37, c8458vT2);
                if (objR == xu) {
                    return xu;
                }
                ks2 = ks;
                et7 = et6;
                ts6 = (TS2) objR;
                if (ts6 instanceof RS2) {
                    return ts6;
                }
            case 8:
                ks2 = (KS) c8458vT2.S;
                et7 = (ET2) c8458vT2.R;
                Gg3.i(objR);
                ts6 = (TS2) objR;
                if (ts6 instanceof RS2) {
                    return ts6;
                }
            case 9:
                str17 = (String) c8458vT2.R;
                Gg3.i(objR);
                str23 = "WhatsApp me '";
                Iterable iterable2 = (Iterable) objR;
                arrayList = new ArrayList(AbstractC7088qM.r(iterable2, 10));
                it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FS) it.next()).a);
                }
                if (arrayList.isEmpty()) {
                    return new RS2(AbstractC6079mb1.e(str23, str17, "' naam NAHI mila, contacts me bhi nahi — kuch bheja NAHI. User se sahi naam ya number poochho."), true, false, false, null, null, 60);
                }
                C8719wS.a(arrayList);
                return new RS2(NK.h(AbstractC0094Ax.n(str23, str17, "' naam NAHI mila, contacts me bhi pakka nahi, kuch bheja NAHI. Milte-julte saved naam: ", AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ". User se poochho: \""), AbstractC6552oM.Q(arrayList, " ya ", null, null, C5779lT2.R, 30), " ko bhejun?\" Jis naam pe haan bole, whatsapp_send_message usi exact naam se dobara bulao; warna sahi naam ya number poochho."), true, false, false, null, null, 60);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:46:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object R(String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) {
        C8994xT2 c8994xT2;
        String str5;
        String str6;
        String str7;
        ET2 et2;
        Object obj;
        String str8;
        MayaAccessibilityService mayaAccessibilityService;
        String str9;
        String str10;
        String str11;
        ET2 et3;
        String str12;
        MayaAccessibilityService mayaAccessibilityService2;
        String strC0;
        if (interfaceC4174fU instanceof C8994xT2) {
            c8994xT2 = (C8994xT2) interfaceC4174fU;
            int i = c8994xT2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8994xT2.Y = i - Integer.MIN_VALUE;
            } else {
                c8994xT2 = new C8994xT2(this, interfaceC4174fU);
            }
        } else {
            c8994xT2 = new C8994xT2(this, interfaceC4174fU);
        }
        C8994xT2 c8994xT3 = c8994xT2;
        Object objV = c8994xT3.W;
        XU xu = XU.O;
        int i2 = c8994xT3.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                String str13 = (String) c8994xT3.V;
                str8 = c8994xT3.U;
                String str14 = c8994xT3.T;
                String str15 = c8994xT3.S;
                et2 = c8994xT3.R;
                Gg3.i(objV);
                obj = objV;
                str5 = str15;
                str7 = str13;
                str6 = str14;
            } else if (i2 == 2) {
                mayaAccessibilityService2 = (MayaAccessibilityService) c8994xT3.V;
                str10 = c8994xT3.U;
                str11 = c8994xT3.T;
                str12 = c8994xT3.S;
                et3 = c8994xT3.R;
                Gg3.i(objV);
                str9 = str12;
                et2 = et3;
                str7 = (String) objV;
                mayaAccessibilityService = mayaAccessibilityService2;
                et2.getClass();
                strC0 = c0(str9, str7);
                if (strC0 == null) {
                    return g(et2, EnumC8978xP2.BAD_NUMBER, null, null, null, str9, null, 46);
                }
                if (!AbstractC8011tn2.o(str10)) {
                    str9 = str10;
                }
                c8994xT3.R = null;
                c8994xT3.S = null;
                c8994xT3.T = null;
                c8994xT3.U = null;
                c8994xT3.V = null;
                c8994xT3.Y = 3;
                objV = et2.V(mayaAccessibilityService, strC0, str11, str9, c8994xT3);
                if (objV == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objV);
            }
            return objV;
        }
        Gg3.i(objV);
        c8994xT3.R = this;
        str5 = str;
        c8994xT3.S = str5;
        str6 = str2;
        c8994xT3.T = str6;
        c8994xT3.U = str3;
        str7 = str4;
        c8994xT3.V = str7;
        c8994xT3.Y = 1;
        Object objA = C3775e.a.a(2500L, c8994xT3);
        if (objA == xu) {
            return xu;
        }
        et2 = this;
        obj = objA;
        str8 = str3;
        mayaAccessibilityService = (MayaAccessibilityService) obj;
        if (mayaAccessibilityService == null) {
            et2.getClass();
            return X();
        }
        if (!et2.p()) {
            return g(et2, EnumC8978xP2.NOT_INSTALLED, null, null, null, null, null, 62);
        }
        if (AbstractC8011tn2.o(str7)) {
            c8994xT3.R = et2;
            c8994xT3.S = str5;
            c8994xT3.T = str6;
            c8994xT3.U = str8;
            c8994xT3.V = mayaAccessibilityService;
            c8994xT3.Y = 2;
            C3809e62 c3809e62 = S72.g;
            Object objD = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(c3809e62, c3809e62.d(et2.a).a).P).d(), 10), c8994xT3);
            if (objD == xu) {
                return xu;
            }
            et3 = et2;
            str12 = str5;
            objV = objD;
            str10 = str8;
            str11 = str6;
            mayaAccessibilityService2 = mayaAccessibilityService;
            str9 = str12;
            et2 = et3;
            str7 = (String) objV;
            mayaAccessibilityService = mayaAccessibilityService2;
        } else {
            str9 = str5;
            str10 = str8;
            str11 = str6;
        }
        et2.getClass();
        strC0 = c0(str9, str7);
        if (strC0 == null) {
            return g(et2, EnumC8978xP2.BAD_NUMBER, null, null, null, str9, null, 46);
        }
        if (!AbstractC8011tn2.o(str10)) {
            str9 = str10;
        }
        c8994xT3.R = null;
        c8994xT3.S = null;
        c8994xT3.T = null;
        c8994xT3.U = null;
        c8994xT3.V = null;
        c8994xT3.Y = 3;
        objV = et2.V(mayaAccessibilityService, strC0, str11, str9, c8994xT3);
        if (objV == xu) {
            return xu;
        }
        return objV;
    }

    public final VS2 S(MayaAccessibilityService mayaAccessibilityService) {
        if (!AbstractC2894ag3.b(mayaAccessibilityService.J(), k())) {
            return null;
        }
        if (h(mayaAccessibilityService) != null) {
            return B(mayaAccessibilityService).isEmpty() ^ true ? VS2.O : VS2.P;
        }
        if (v(mayaAccessibilityService) != null) {
            return VS2.Q;
        }
        return null;
    }

    public final EnumC8174uP2 T(MayaAccessibilityService mayaAccessibilityService, String str) {
        String string;
        if (!m(mayaAccessibilityService)) {
            return EnumC8174uP2.R;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/entry", mayaAccessibilityService);
        if (accessibilityNodeInfoE == null && (accessibilityNodeInfoE = mayaAccessibilityService.r()) == null) {
            return EnumC8174uP2.Q;
        }
        CharSequence text = accessibilityNodeInfoE.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        boolean zO = AbstractC8011tn2.o(string2);
        EnumC8174uP2 enumC8174uP2 = EnumC8174uP2.O;
        if (zO) {
            return enumC8174uP2;
        }
        String strG = AbstractC0094Ax.g(str, 20);
        return (!(AbstractC8011tn2.o(strG) ^ true) || AbstractC5868ln2.x(string2, strG, true)) ? EnumC8174uP2.P : enumC8174uP2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0291  */
    /* JADX WARN: Code duplicated, block: B:103:0x0294  */
    /* JADX WARN: Code duplicated, block: B:104:0x0296  */
    /* JADX WARN: Code duplicated, block: B:106:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x029e  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:49:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x014e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0165  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:57:0x0183 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0184  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0202  */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    /* JADX WARN: Code duplicated, block: B:81:0x021a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0227  */
    /* JADX WARN: Code duplicated, block: B:86:0x022d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0230  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0250  */
    /* JADX WARN: Code duplicated, block: B:93:0x0253  */
    /* JADX WARN: Code duplicated, block: B:95:0x0286  */
    /* JADX WARN: Code duplicated, block: B:97:0x0289  */
    /* JADX WARN: Code duplicated, block: B:99:0x028c  */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0149 -> B:83:0x0221). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0218 -> B:82:0x021b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum U(com.getmaya.android.automation.MayaAccessibilityService r26, java.lang.String r27, long r28, boolean r30, defpackage.InterfaceC4174fU r31) {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.U(com.getmaya.android.automation.MayaAccessibilityService, java.lang.String, long, boolean, fU):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:35:0x0106  */
    /* JADX WARN: Code duplicated, block: B:36:0x011a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object V(MayaAccessibilityService mayaAccessibilityService, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C9530zT2 c9530zT2;
        MayaAccessibilityService mayaAccessibilityService2;
        String str4;
        String str5;
        ET2 et2;
        MayaAccessibilityService mayaAccessibilityService3;
        String str6;
        String str7;
        ET2 et3;
        Enum enumU;
        ET2 et4;
        String str8;
        String str9;
        EnumC8978xP2 enumC8978xP2;
        if (interfaceC4174fU instanceof C9530zT2) {
            c9530zT2 = (C9530zT2) interfaceC4174fU;
            int i = c9530zT2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9530zT2.X = i - Integer.MIN_VALUE;
            } else {
                c9530zT2 = new C9530zT2(this, interfaceC4174fU);
            }
        } else {
            c9530zT2 = new C9530zT2(this, interfaceC4174fU);
        }
        C9530zT2 c9530zT3 = c9530zT2;
        Object obj = c9530zT3.V;
        XU xu = XU.O;
        int i2 = c9530zT3.X;
        if (i2 != 0) {
            if (i2 == 1) {
                String str10 = c9530zT3.U;
                String str11 = (String) c9530zT3.T;
                MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c9530zT3.S;
                et2 = (ET2) c9530zT3.R;
                Gg3.i(obj);
                mayaAccessibilityService2 = mayaAccessibilityService4;
                str5 = str10;
                str4 = str11;
            } else if (i2 == 2) {
                String str12 = c9530zT3.U;
                String str13 = (String) c9530zT3.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) c9530zT3.S;
                ET2 et5 = (ET2) c9530zT3.R;
                Gg3.i(obj);
                str7 = str12;
                str6 = str13;
                et3 = et5;
                c9530zT3.R = str6;
                c9530zT3.S = str7;
                c9530zT3.T = et3;
                c9530zT3.U = null;
                c9530zT3.X = 3;
                enumU = et3.U(mayaAccessibilityService3, str6, 9000L, false, c9530zT3);
                if (enumU == xu) {
                    return xu;
                }
                et4 = et3;
                obj = enumU;
                str8 = str7;
                str9 = str6;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                et4 = (ET2) c9530zT3.T;
                str8 = (String) c9530zT3.S;
                str9 = (String) c9530zT3.R;
                Gg3.i(obj);
            }
            enumC8978xP2 = (EnumC8978xP2) obj;
            et4.getClass();
            if (enumC8978xP2 == null) {
                return g(et4, enumC8978xP2, null, null, "message", null, null, 54);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C7324rE0.E(str9);
            return new SS2(AbstractC6079mb1.e("Message ", str8, " ko bhej diya WhatsApp pe."), 6, (String) null);
        }
        Gg3.i(obj);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/" + str + "?text=" + Uri.encode(str2)));
        intent.setPackage(k());
        intent.addFlags(335544320);
        try {
            this.a.startActivity(intent);
            c9530zT3.R = this;
            mayaAccessibilityService2 = mayaAccessibilityService;
            c9530zT3.S = mayaAccessibilityService2;
            str4 = str2;
            c9530zT3.T = str4;
            str5 = str3;
            c9530zT3.U = str5;
            c9530zT3.X = 1;
            if (R03.b(300L, c9530zT3) == xu) {
                return xu;
            }
            et2 = this;
        } catch (Exception e2) {
            return g(this, EnumC8978xP2.LINK_FAILED, null, null, null, e2.getClass().getSimpleName(), null, 46);
        }
        P42 p42 = P42.a;
        c9530zT3.R = et2;
        c9530zT3.S = mayaAccessibilityService2;
        c9530zT3.T = str4;
        c9530zT3.U = str5;
        c9530zT3.X = 2;
        P42.k("wa_text", str5, c9530zT3);
        if (UG2.a == xu) {
            return xu;
        }
        mayaAccessibilityService3 = mayaAccessibilityService2;
        str6 = str4;
        str7 = str5;
        et3 = et2;
        c9530zT3.R = str6;
        c9530zT3.S = str7;
        c9530zT3.T = et3;
        c9530zT3.U = null;
        c9530zT3.X = 3;
        enumU = et3.U(mayaAccessibilityService3, str6, 9000L, false, c9530zT3);
        if (enumU == xu) {
            return xu;
        }
        et4 = et3;
        obj = enumU;
        str8 = str7;
        str9 = str6;
        enumC8978xP2 = (EnumC8978xP2) obj;
        et4.getClass();
        if (enumC8978xP2 == null) {
            return g(et4, enumC8978xP2, null, null, "message", null, null, 54);
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
        C7324rE0.E(str9);
        return new SS2(AbstractC6079mb1.e("Message ", str8, " ko bhej diya WhatsApp pe."), 6, (String) null);
    }

    public final AccessibilityNodeInfo Y(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        Object next;
        Object next2;
        CharSequence text;
        CharSequence text2;
        Iterator it = mayaAccessibilityService.n(k().concat(":id/contactpicker_row_name")).iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List list = UT2.a;
            text2 = ((AccessibilityNodeInfo) next).getText();
        } while (!UT2.b(text2 != null ? text2.toString() : null));
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        Iterator it2 = AbstractC6820pM.i("My status", "Status").iterator();
        while (it2.hasNext()) {
            Iterator it3 = mayaAccessibilityService.m((String) it2.next()).iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                List list2 = UT2.a;
                text = ((AccessibilityNodeInfo) next2).getText();
            } while (!UT2.b(text != null ? text.toString() : null));
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next2;
            if (accessibilityNodeInfo2 != null) {
                return accessibilityNodeInfo2;
            }
        }
        ArrayList arrayListI = mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 11));
        for (Object obj2 : arrayListI) {
            if (!AbstractC8011tn2.n(AbstractC5868ln2.s0(MayaAccessibilityService.A((AccessibilityNodeInfo) obj2)).toString(), "status")) {
                obj = obj2;
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
        return accessibilityNodeInfo3 == null ? (AccessibilityNodeInfo) AbstractC6552oM.K(arrayListI) : accessibilityNodeInfo3;
    }

    public final boolean a0(MayaAccessibilityService mayaAccessibilityService) {
        AccessibilityNodeInfo accessibilityNodeInfoZ;
        Object nu1;
        CharSequence text;
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/recipients", mayaAccessibilityService);
        String string = (accessibilityNodeInfoE == null || (text = accessibilityNodeInfoE.getText()) == null) ? null : text.toString();
        if ((string != null && !AbstractC8011tn2.o(string)) || N(mayaAccessibilityService) != null) {
            return true;
        }
        AccessibilityNodeInfo accessibilityNodeInfoY = Y(mayaAccessibilityService);
        if (accessibilityNodeInfoY == null || (accessibilityNodeInfoZ = Z(mayaAccessibilityService, accessibilityNodeInfoY)) == null) {
            return false;
        }
        try {
            accessibilityNodeInfoZ.refresh();
            nu1 = Boolean.valueOf(accessibilityNodeInfoZ.isChecked());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Enum b(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        XS2 xs2;
        if (interfaceC4174fU instanceof XS2) {
            xs2 = (XS2) interfaceC4174fU;
            int i = xs2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                xs2.T = i - Integer.MIN_VALUE;
            } else {
                xs2 = new XS2(this, interfaceC4174fU);
            }
        } else {
            xs2 = new XS2(this, interfaceC4174fU);
        }
        XS2 xs3 = xs2;
        Object objB0 = xs3.R;
        XU xu = XU.O;
        int i2 = xs3.T;
        if (i2 == 0) {
            Gg3.i(objB0);
            InterfaceC0035Ai0 c5807la2 = new C5807la2(this, mayaAccessibilityService, str, z, z2);
            xs3.T = 1;
            objB0 = mayaAccessibilityService.b0(1500L, 150L, c5807la2, xs3);
            if (objB0 == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objB0);
        }
        US2 us2 = (US2) objB0;
        return us2 == null ? US2.O : us2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public final Object b0(MayaAccessibilityService mayaAccessibilityService, long j, InterfaceC4174fU interfaceC4174fU) {
        AT2 at2;
        ET2 et2;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        ET2 et3;
        Rect rectD;
        boolean zH;
        N42 n42;
        long jU0;
        ET2 et4;
        AccessibilityNodeInfo accessibilityNodeInfoE;
        if (interfaceC4174fU instanceof AT2) {
            at2 = (AT2) interfaceC4174fU;
            int i = at2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                at2.W = i - Integer.MIN_VALUE;
            } else {
                at2 = new AT2(this, interfaceC4174fU);
            }
        } else {
            at2 = new AT2(this, interfaceC4174fU);
        }
        AT2 at3 = at2;
        Object objB0 = at3.U;
        XU xu = XU.O;
        int i2 = at3.W;
        if (i2 != 0) {
            if (i2 == 1) {
                mayaAccessibilityService2 = at3.S;
                et2 = at3.R;
                Gg3.i(objB0);
            } else if (i2 == 2) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = at3.T;
                MayaAccessibilityService mayaAccessibilityService3 = at3.S;
                et3 = at3.R;
                Gg3.i(objB0);
                accessibilityNodeInfo = accessibilityNodeInfo2;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                if (!((Boolean) objB0).booleanValue()) {
                    mayaAccessibilityService2.getClass();
                    rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                    if (rectD != null || rectD.width() <= 0) {
                        zH = mayaAccessibilityService2.h(accessibilityNodeInfo);
                    } else {
                        zH = mayaAccessibilityService2.T(rectD.exactCenterX(), rectD.exactCenterY());
                    }
                    return Boolean.valueOf(zH);
                }
                P42 p42 = P42.a;
                at3.R = et3;
                at3.S = mayaAccessibilityService2;
                at3.T = null;
                at3.W = 3;
                n42 = (N42) at3.P.N(N42.f0);
                if (n42 != null) {
                    jU0 = n42.u0();
                } else {
                    jU0 = 0;
                }
                objB0 = Boolean.valueOf(jU0 > 0);
                if (objB0 == xu) {
                    return xu;
                }
                et4 = et3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mayaAccessibilityService2 = at3.S;
                et4 = at3.R;
                Gg3.i(objB0);
            }
            if (((Boolean) objB0).booleanValue()) {
                accessibilityNodeInfoE = AbstractC8442vP2.e(et4, ":id/entry", mayaAccessibilityService2);
                if (accessibilityNodeInfoE == null) {
                    accessibilityNodeInfoE = mayaAccessibilityService2.r();
                }
                if (accessibilityNodeInfoE != null) {
                    MayaAccessibilityService.Q(accessibilityNodeInfoE, "");
                }
                AbstractC3806e6.c("WA send not pressed: the same message already went");
            } else {
                AbstractC3806e6.c("WA send stopped by the user before Send");
            }
            return Boolean.FALSE;
        }
        Gg3.i(objB0);
        ZS2 zs2 = new ZS2(this, mayaAccessibilityService, 19);
        at3.R = this;
        at3.S = mayaAccessibilityService;
        at3.W = 1;
        MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
        objB0 = mayaAccessibilityService.b0(j, 250L, zs2, at3);
        if (objB0 == xu) {
            return xu;
        }
        et2 = this;
        mayaAccessibilityService2 = mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB0;
        if (accessibilityNodeInfo3 == null) {
            return Boolean.FALSE;
        }
        if (!et2.m(mayaAccessibilityService2)) {
            AbstractC3806e6.c("WA send not pressed: WhatsApp is not on screen");
            return Boolean.FALSE;
        }
        P42 p43 = P42.a;
        at3.R = et2;
        at3.S = mayaAccessibilityService2;
        at3.T = accessibilityNodeInfo3;
        at3.W = 2;
        Boolean boolF = P42.f(System.currentTimeMillis(), at3);
        if (boolF == xu) {
            return xu;
        }
        ET2 et5 = et2;
        accessibilityNodeInfo = accessibilityNodeInfo3;
        objB0 = boolF;
        et3 = et5;
        if (!((Boolean) objB0).booleanValue()) {
            mayaAccessibilityService2.getClass();
            rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
            if (rectD != null) {
                zH = mayaAccessibilityService2.h(accessibilityNodeInfo);
            } else {
                zH = mayaAccessibilityService2.h(accessibilityNodeInfo);
            }
            return Boolean.valueOf(zH);
        }
        P42 p44 = P42.a;
        at3.R = et3;
        at3.S = mayaAccessibilityService2;
        at3.T = null;
        at3.W = 3;
        n42 = (N42) at3.P.N(N42.f0);
        if (n42 != null) {
            jU0 = n42.u0();
        } else {
            jU0 = 0;
        }
        objB0 = Boolean.valueOf(jU0 > 0);
        if (objB0 == xu) {
            return xu;
        }
        et4 = et3;
        if (((Boolean) objB0).booleanValue()) {
            accessibilityNodeInfoE = AbstractC8442vP2.e(et4, ":id/entry", mayaAccessibilityService2);
            if (accessibilityNodeInfoE == null) {
                accessibilityNodeInfoE = mayaAccessibilityService2.r();
            }
            if (accessibilityNodeInfoE != null) {
                MayaAccessibilityService.Q(accessibilityNodeInfoE, "");
            }
            AbstractC3806e6.c("WA send not pressed: the same message already went");
        } else {
            AbstractC3806e6.c("WA send stopped by the user before Send");
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        YS2 ys2;
        if (interfaceC4174fU instanceof YS2) {
            ys2 = (YS2) interfaceC4174fU;
            int i = ys2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                ys2.T = i - Integer.MIN_VALUE;
            } else {
                ys2 = new YS2(this, interfaceC4174fU);
            }
        } else {
            ys2 = new YS2(this, interfaceC4174fU);
        }
        YS2 ys3 = ys2;
        Object objB0 = ys3.R;
        Object obj = XU.O;
        int i2 = ys3.T;
        if (i2 == 0) {
            Gg3.i(objB0);
            InterfaceC0035Ai0 zs2 = new ZS2(this, mayaAccessibilityService, 0);
            ys3.T = 1;
            objB0 = mayaAccessibilityService.b0(1500L, 150L, zs2, ys3);
            if (objB0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objB0);
        }
        Boolean bool = (Boolean) objB0;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a6 -> B:27:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(com.getmaya.android.automation.MayaAccessibilityService r22, android.content.Intent r23, defpackage.InterfaceC4174fU r24) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.d(com.getmaya.android.automation.MayaAccessibilityService, android.content.Intent, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:32:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    /* JADX WARN: Code duplicated, block: B:35:0x010a  */
    /* JADX WARN: Code duplicated, block: B:36:0x010d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0110  */
    /* JADX WARN: Code duplicated, block: B:40:0x0114  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154  */
    /* JADX WARN: Code duplicated, block: B:53:0x0165  */
    /* JADX WARN: Code duplicated, block: B:55:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x017d  */
    /* JADX WARN: Code duplicated, block: B:59:0x018d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C3103bT2 c3103bT2;
        String str2;
        Object objA;
        ET2 et2;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService;
        ET2 et3;
        boolean z3;
        Object objU;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        ET2 et4;
        boolean z4;
        TS2 ts2;
        SS2 ss2;
        String str4;
        String str5;
        String str6;
        ET2 et5;
        Object objB0;
        String str7;
        MayaAccessibilityService mayaAccessibilityService3;
        String str8;
        ET2 et6;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object objH;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        ET2 et7;
        String str9;
        String str10;
        String str11;
        MayaAccessibilityService mayaAccessibilityService4;
        String str12;
        String str13;
        String str14;
        ET2 et8;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        AccessibilityNodeInfo parent;
        if (interfaceC4174fU instanceof C3103bT2) {
            c3103bT2 = (C3103bT2) interfaceC4174fU;
            int i = c3103bT2.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3103bT2.Z = i - Integer.MIN_VALUE;
            } else {
                c3103bT2 = new C3103bT2(this, interfaceC4174fU);
            }
        } else {
            c3103bT2 = new C3103bT2(this, interfaceC4174fU);
        }
        Object obj = c3103bT2.X;
        XU xu = XU.O;
        int i2 = c3103bT2.Z;
        EnumC8710wP2 enumC8710wP2 = EnumC8710wP2.S;
        switch (i2) {
            case 0:
                Gg3.i(obj);
                c3103bT2.R = this;
                str2 = str;
                c3103bT2.S = str2;
                c3103bT2.W = z;
                c3103bT2.Z = 1;
                objA = C3775e.a.a(2500L, c3103bT2);
                if (objA == xu) {
                    return xu;
                }
                et2 = this;
                z2 = z;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    et2.getClass();
                    return X();
                }
                c3103bT2.R = et2;
                c3103bT2.S = str2;
                c3103bT2.T = mayaAccessibilityService;
                c3103bT2.W = z2;
                c3103bT2.Z = 2;
                et3 = et2;
                z3 = z2;
                objU = u(et2, mayaAccessibilityService, str2, false, null, enumC8710wP2, c3103bT2, 28);
                if (objU == xu) {
                    return xu;
                }
                str3 = str2;
                obj = objU;
                mayaAccessibilityService2 = mayaAccessibilityService;
                et4 = et3;
                z4 = z3;
                ts2 = (TS2) obj;
                if (ts2 instanceof RS2) {
                    return ts2;
                }
                if (ts2 instanceof SS2) {
                    ss2 = (SS2) ts2;
                } else {
                    ss2 = null;
                }
                if (ss2 != null || (str4 = ss2.b) == null) {
                    str4 = str3;
                }
                if (z4) {
                    str5 = "Video call";
                } else {
                    str5 = "Voice call";
                }
                str6 = str5;
                EU eu = new EU(z4, mayaAccessibilityService2, et4, 11);
                c3103bT2.R = et4;
                c3103bT2.S = mayaAccessibilityService2;
                c3103bT2.T = str4;
                c3103bT2.U = str6;
                c3103bT2.Z = 3;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                et5 = et4;
                objB0 = mayaAccessibilityService2.b0(4000L, 250L, eu, c3103bT2);
                if (objB0 == xu) {
                    return xu;
                }
                str7 = str4;
                obj = objB0;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str8 = str6;
                et6 = et5;
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo == null) {
                    return g(et6, EnumC8978xP2.CALL_BUTTON_MISSING, enumC8710wP2, str7, null, str8, null, 40);
                }
                P42 p42 = P42.a;
                c3103bT2.R = et6;
                c3103bT2.S = mayaAccessibilityService3;
                c3103bT2.T = str7;
                c3103bT2.U = str8;
                c3103bT2.V = accessibilityNodeInfo;
                c3103bT2.Z = 4;
                objH = P42.a.h("wa_call", str7, System.currentTimeMillis(), c3103bT2);
                if (objH == xu) {
                    return xu;
                }
                String str15 = str8;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                obj = objH;
                et7 = et6;
                str9 = str7;
                str10 = str15;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC3806e6.c("WA call not pressed: stopped before the call button");
                    return new RS2("Call NAHI lagaya - call button dabane se pehle hi rok diya.", false, false, false, "nothing_to_do", EnumC8978xP2.STOPPED, 14);
                }
                if (!mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                    P42 p43 = P42.a;
                    c3103bT2.R = et7;
                    c3103bT2.S = str9;
                    c3103bT2.T = str10;
                    c3103bT2.U = null;
                    c3103bT2.V = null;
                    c3103bT2.Z = 5;
                    P42.l(c3103bT2);
                    if (UG2.a == xu) {
                        return xu;
                    }
                    str13 = str10;
                    str14 = str9;
                    et8 = et7;
                    return g(et8, EnumC8978xP2.CALL_TAP_FAILED, enumC8710wP2, str14, null, str13, null, 40);
                }
                c3103bT2.R = mayaAccessibilityService3;
                c3103bT2.S = str9;
                c3103bT2.T = str10;
                c3103bT2.U = null;
                c3103bT2.V = null;
                c3103bT2.Z = 6;
                if (R03.b(900L, c3103bT2) == xu) {
                    return xu;
                }
                str11 = str10;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str12 = str9;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService4.m("Call"));
                if (accessibilityNodeInfo3 != null && (accessibilityNodeInfo3.isClickable() || ((parent = accessibilityNodeInfo3.getParent()) != null && parent.isClickable()))) {
                    mayaAccessibilityService4.h(accessibilityNodeInfo3);
                }
                return new SS2(AbstractC6079mb1.f("Started WhatsApp ", str11, " with ", str12, "."), 4, str12);
            case 1:
                boolean z5 = c3103bT2.W;
                String str16 = (String) c3103bT2.S;
                ET2 et9 = (ET2) c3103bT2.R;
                Gg3.i(obj);
                z2 = z5;
                et2 = et9;
                objA = obj;
                str2 = str16;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    et2.getClass();
                    return X();
                }
                c3103bT2.R = et2;
                c3103bT2.S = str2;
                c3103bT2.T = mayaAccessibilityService;
                c3103bT2.W = z2;
                c3103bT2.Z = 2;
                et3 = et2;
                z3 = z2;
                objU = u(et2, mayaAccessibilityService, str2, false, null, enumC8710wP2, c3103bT2, 28);
                if (objU == xu) {
                    return xu;
                }
                str3 = str2;
                obj = objU;
                mayaAccessibilityService2 = mayaAccessibilityService;
                et4 = et3;
                z4 = z3;
                ts2 = (TS2) obj;
                if (ts2 instanceof RS2) {
                    return ts2;
                }
                if (ts2 instanceof SS2) {
                    ss2 = (SS2) ts2;
                } else {
                    ss2 = null;
                }
                if (ss2 != null) {
                    str4 = str3;
                } else {
                    str4 = str3;
                }
                if (z4) {
                    str5 = "Video call";
                } else {
                    str5 = "Voice call";
                }
                str6 = str5;
                EU eu2 = new EU(z4, mayaAccessibilityService2, et4, 11);
                c3103bT2.R = et4;
                c3103bT2.S = mayaAccessibilityService2;
                c3103bT2.T = str4;
                c3103bT2.U = str6;
                c3103bT2.Z = 3;
                MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.V;
                et5 = et4;
                objB0 = mayaAccessibilityService2.b0(4000L, 250L, eu2, c3103bT2);
                if (objB0 == xu) {
                    return xu;
                }
                str7 = str4;
                obj = objB0;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str8 = str6;
                et6 = et5;
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo == null) {
                    return g(et6, EnumC8978xP2.CALL_BUTTON_MISSING, enumC8710wP2, str7, null, str8, null, 40);
                }
                P42 p44 = P42.a;
                c3103bT2.R = et6;
                c3103bT2.S = mayaAccessibilityService3;
                c3103bT2.T = str7;
                c3103bT2.U = str8;
                c3103bT2.V = accessibilityNodeInfo;
                c3103bT2.Z = 4;
                objH = P42.a.h("wa_call", str7, System.currentTimeMillis(), c3103bT2);
                if (objH == xu) {
                    return xu;
                }
                String str17 = str8;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                obj = objH;
                et7 = et6;
                str9 = str7;
                str10 = str17;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC3806e6.c("WA call not pressed: stopped before the call button");
                    return new RS2("Call NAHI lagaya - call button dabane se pehle hi rok diya.", false, false, false, "nothing_to_do", EnumC8978xP2.STOPPED, 14);
                }
                if (!mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                    P42 p45 = P42.a;
                    c3103bT2.R = et7;
                    c3103bT2.S = str9;
                    c3103bT2.T = str10;
                    c3103bT2.U = null;
                    c3103bT2.V = null;
                    c3103bT2.Z = 5;
                    P42.l(c3103bT2);
                    if (UG2.a == xu) {
                        return xu;
                    }
                    str13 = str10;
                    str14 = str9;
                    et8 = et7;
                    return g(et8, EnumC8978xP2.CALL_TAP_FAILED, enumC8710wP2, str14, null, str13, null, 40);
                }
                c3103bT2.R = mayaAccessibilityService3;
                c3103bT2.S = str9;
                c3103bT2.T = str10;
                c3103bT2.U = null;
                c3103bT2.V = null;
                c3103bT2.Z = 6;
                if (R03.b(900L, c3103bT2) == xu) {
                    return xu;
                }
                str11 = str10;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str12 = str9;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService4.m("Call"));
                if (accessibilityNodeInfo3 != null) {
                    mayaAccessibilityService4.h(accessibilityNodeInfo3);
                }
                return new SS2(AbstractC6079mb1.f("Started WhatsApp ", str11, " with ", str12, "."), 4, str12);
            case 2:
                z4 = c3103bT2.W;
                MayaAccessibilityService mayaAccessibilityService7 = (MayaAccessibilityService) c3103bT2.T;
                str3 = (String) c3103bT2.S;
                ET2 et10 = (ET2) c3103bT2.R;
                Gg3.i(obj);
                mayaAccessibilityService2 = mayaAccessibilityService7;
                et4 = et10;
                ts2 = (TS2) obj;
                if (ts2 instanceof RS2) {
                    return ts2;
                }
                if (ts2 instanceof SS2) {
                    ss2 = (SS2) ts2;
                } else {
                    ss2 = null;
                }
                if (ss2 != null) {
                    str4 = str3;
                } else {
                    str4 = str3;
                }
                if (z4) {
                    str5 = "Video call";
                } else {
                    str5 = "Voice call";
                }
                str6 = str5;
                EU eu3 = new EU(z4, mayaAccessibilityService2, et4, 11);
                c3103bT2.R = et4;
                c3103bT2.S = mayaAccessibilityService2;
                c3103bT2.T = str4;
                c3103bT2.U = str6;
                c3103bT2.Z = 3;
                MayaAccessibilityService mayaAccessibilityService8 = MayaAccessibilityService.V;
                et5 = et4;
                objB0 = mayaAccessibilityService2.b0(4000L, 250L, eu3, c3103bT2);
                if (objB0 == xu) {
                    return xu;
                }
                str7 = str4;
                obj = objB0;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str8 = str6;
                et6 = et5;
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo == null) {
                    return g(et6, EnumC8978xP2.CALL_BUTTON_MISSING, enumC8710wP2, str7, null, str8, null, 40);
                }
                P42 p46 = P42.a;
                c3103bT2.R = et6;
                c3103bT2.S = mayaAccessibilityService3;
                c3103bT2.T = str7;
                c3103bT2.U = str8;
                c3103bT2.V = accessibilityNodeInfo;
                c3103bT2.Z = 4;
                objH = P42.a.h("wa_call", str7, System.currentTimeMillis(), c3103bT2);
                if (objH == xu) {
                    return xu;
                }
                String str18 = str8;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                obj = objH;
                et7 = et6;
                str9 = str7;
                str10 = str18;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC3806e6.c("WA call not pressed: stopped before the call button");
                    return new RS2("Call NAHI lagaya - call button dabane se pehle hi rok diya.", false, false, false, "nothing_to_do", EnumC8978xP2.STOPPED, 14);
                }
                if (!mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                    P42 p47 = P42.a;
                    c3103bT2.R = et7;
                    c3103bT2.S = str9;
                    c3103bT2.T = str10;
                    c3103bT2.U = null;
                    c3103bT2.V = null;
                    c3103bT2.Z = 5;
                    P42.l(c3103bT2);
                    if (UG2.a == xu) {
                        return xu;
                    }
                    str13 = str10;
                    str14 = str9;
                    et8 = et7;
                    return g(et8, EnumC8978xP2.CALL_TAP_FAILED, enumC8710wP2, str14, null, str13, null, 40);
                }
                c3103bT2.R = mayaAccessibilityService3;
                c3103bT2.S = str9;
                c3103bT2.T = str10;
                c3103bT2.U = null;
                c3103bT2.V = null;
                c3103bT2.Z = 6;
                if (R03.b(900L, c3103bT2) == xu) {
                    return xu;
                }
                str11 = str10;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str12 = str9;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService4.m("Call"));
                if (accessibilityNodeInfo3 != null) {
                    mayaAccessibilityService4.h(accessibilityNodeInfo3);
                }
                return new SS2(AbstractC6079mb1.f("Started WhatsApp ", str11, " with ", str12, "."), 4, str12);
            case 3:
                str8 = c3103bT2.U;
                str7 = (String) c3103bT2.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) c3103bT2.S;
                et6 = (ET2) c3103bT2.R;
                Gg3.i(obj);
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo == null) {
                    return g(et6, EnumC8978xP2.CALL_BUTTON_MISSING, enumC8710wP2, str7, null, str8, null, 40);
                }
                P42 p48 = P42.a;
                c3103bT2.R = et6;
                c3103bT2.S = mayaAccessibilityService3;
                c3103bT2.T = str7;
                c3103bT2.U = str8;
                c3103bT2.V = accessibilityNodeInfo;
                c3103bT2.Z = 4;
                objH = P42.a.h("wa_call", str7, System.currentTimeMillis(), c3103bT2);
                if (objH == xu) {
                    return xu;
                }
                String str19 = str8;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                obj = objH;
                et7 = et6;
                str9 = str7;
                str10 = str19;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC3806e6.c("WA call not pressed: stopped before the call button");
                    return new RS2("Call NAHI lagaya - call button dabane se pehle hi rok diya.", false, false, false, "nothing_to_do", EnumC8978xP2.STOPPED, 14);
                }
                if (!mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                    P42 p49 = P42.a;
                    c3103bT2.R = et7;
                    c3103bT2.S = str9;
                    c3103bT2.T = str10;
                    c3103bT2.U = null;
                    c3103bT2.V = null;
                    c3103bT2.Z = 5;
                    P42.l(c3103bT2);
                    if (UG2.a == xu) {
                        return xu;
                    }
                    str13 = str10;
                    str14 = str9;
                    et8 = et7;
                    return g(et8, EnumC8978xP2.CALL_TAP_FAILED, enumC8710wP2, str14, null, str13, null, 40);
                }
                c3103bT2.R = mayaAccessibilityService3;
                c3103bT2.S = str9;
                c3103bT2.T = str10;
                c3103bT2.U = null;
                c3103bT2.V = null;
                c3103bT2.Z = 6;
                if (R03.b(900L, c3103bT2) == xu) {
                    return xu;
                }
                str11 = str10;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str12 = str9;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService4.m("Call"));
                if (accessibilityNodeInfo3 != null) {
                    mayaAccessibilityService4.h(accessibilityNodeInfo3);
                }
                return new SS2(AbstractC6079mb1.f("Started WhatsApp ", str11, " with ", str12, "."), 4, str12);
            case 4:
                accessibilityNodeInfo2 = c3103bT2.V;
                str10 = c3103bT2.U;
                String str20 = (String) c3103bT2.T;
                MayaAccessibilityService mayaAccessibilityService9 = (MayaAccessibilityService) c3103bT2.S;
                et7 = (ET2) c3103bT2.R;
                Gg3.i(obj);
                str9 = str20;
                mayaAccessibilityService3 = mayaAccessibilityService9;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC3806e6.c("WA call not pressed: stopped before the call button");
                    return new RS2("Call NAHI lagaya - call button dabane se pehle hi rok diya.", false, false, false, "nothing_to_do", EnumC8978xP2.STOPPED, 14);
                }
                if (!mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                    P42 p410 = P42.a;
                    c3103bT2.R = et7;
                    c3103bT2.S = str9;
                    c3103bT2.T = str10;
                    c3103bT2.U = null;
                    c3103bT2.V = null;
                    c3103bT2.Z = 5;
                    P42.l(c3103bT2);
                    if (UG2.a == xu) {
                        return xu;
                    }
                    str13 = str10;
                    str14 = str9;
                    et8 = et7;
                    return g(et8, EnumC8978xP2.CALL_TAP_FAILED, enumC8710wP2, str14, null, str13, null, 40);
                }
                c3103bT2.R = mayaAccessibilityService3;
                c3103bT2.S = str9;
                c3103bT2.T = str10;
                c3103bT2.U = null;
                c3103bT2.V = null;
                c3103bT2.Z = 6;
                if (R03.b(900L, c3103bT2) == xu) {
                    return xu;
                }
                str11 = str10;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str12 = str9;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService4.m("Call"));
                if (accessibilityNodeInfo3 != null) {
                    mayaAccessibilityService4.h(accessibilityNodeInfo3);
                }
                return new SS2(AbstractC6079mb1.f("Started WhatsApp ", str11, " with ", str12, "."), 4, str12);
            case 5:
                String str21 = (String) c3103bT2.T;
                String str22 = (String) c3103bT2.S;
                ET2 et11 = (ET2) c3103bT2.R;
                Gg3.i(obj);
                et8 = et11;
                str13 = str21;
                str14 = str22;
                return g(et8, EnumC8978xP2.CALL_TAP_FAILED, enumC8710wP2, str14, null, str13, null, 40);
            case 6:
                str11 = (String) c3103bT2.T;
                str12 = (String) c3103bT2.S;
                mayaAccessibilityService4 = (MayaAccessibilityService) c3103bT2.R;
                Gg3.i(obj);
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService4.m("Call"));
                if (accessibilityNodeInfo3 != null) {
                    mayaAccessibilityService4.h(accessibilityNodeInfo3);
                }
                return new SS2(AbstractC6079mb1.f("Started WhatsApp ", str11, " with ", str12, "."), 4, str12);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
    /* JADX WARN: Code duplicated, block: B:46:0x0139  */
    /* JADX WARN: Code duplicated, block: B:48:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x017b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0188  */
    /* JADX WARN: Code duplicated, block: B:60:0x019b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object e0(InterfaceC4174fU interfaceC4174fU, MayaAccessibilityService mayaAccessibilityService, String str, String str2, boolean z) {
        BT2 bt2;
        String str3;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService2;
        String str4;
        ET2 et2;
        boolean zQ;
        String str5;
        String str6;
        MayaAccessibilityService mayaAccessibilityService3;
        ET2 et3;
        ET2 et4;
        ET2 et5;
        String str7;
        String str8;
        ET2 et6;
        Enum enumU;
        String str9;
        String str10;
        EnumC8978xP2 enumC8978xP2;
        if (interfaceC4174fU instanceof BT2) {
            bt2 = (BT2) interfaceC4174fU;
            int i = bt2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bt2.Y = i - Integer.MIN_VALUE;
            } else {
                bt2 = new BT2(this, interfaceC4174fU);
            }
        } else {
            bt2 = new BT2(this, interfaceC4174fU);
        }
        BT2 bt3 = bt2;
        Object objB0 = bt3.W;
        XU xu = XU.O;
        int i2 = bt3.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                z2 = bt3.V;
                str3 = bt3.U;
                str4 = (String) bt3.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) bt3.S;
                ET2 et7 = (ET2) bt3.R;
                Gg3.i(objB0);
                et2 = et7;
            } else if (i2 == 2) {
                str5 = bt3.U;
                str6 = (String) bt3.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) bt3.S;
                et4 = (ET2) bt3.R;
                Gg3.i(objB0);
                zQ = ((Boolean) objB0).booleanValue();
                et3 = et4;
                if (!zQ) {
                    return g(et3, EnumC8978xP2.TEXT_NOT_TYPED, null, str6, null, null, null, 58);
                }
                bt3.R = et3;
                bt3.S = mayaAccessibilityService3;
                bt3.T = str6;
                bt3.U = str5;
                bt3.Y = 3;
                if (R03.b(400L, bt3) == xu) {
                    return xu;
                }
                et5 = et3;
                P42 p42 = P42.a;
                bt3.R = et5;
                bt3.S = mayaAccessibilityService3;
                bt3.T = str6;
                bt3.U = str5;
                bt3.Y = 4;
                P42.k("wa_text", str6, bt3);
                if (UG2.a == xu) {
                    return xu;
                }
                str7 = str5;
                str8 = str6;
                et6 = et5;
                bt3.R = str8;
                bt3.S = str7;
                bt3.T = et6;
                bt3.U = null;
                bt3.Y = 5;
                enumU = et6.U(mayaAccessibilityService3, str7, 4000L, true, bt3);
                if (enumU == xu) {
                    return xu;
                }
                str9 = str8;
                str10 = str7;
                objB0 = enumU;
            } else if (i2 == 3) {
                str5 = bt3.U;
                str6 = (String) bt3.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) bt3.S;
                et5 = (ET2) bt3.R;
                Gg3.i(objB0);
                P42 p43 = P42.a;
                bt3.R = et5;
                bt3.S = mayaAccessibilityService3;
                bt3.T = str6;
                bt3.U = str5;
                bt3.Y = 4;
                P42.k("wa_text", str6, bt3);
                if (UG2.a == xu) {
                    return xu;
                }
                str7 = str5;
                str8 = str6;
                et6 = et5;
                bt3.R = str8;
                bt3.S = str7;
                bt3.T = et6;
                bt3.U = null;
                bt3.Y = 5;
                enumU = et6.U(mayaAccessibilityService3, str7, 4000L, true, bt3);
                if (enumU == xu) {
                    return xu;
                }
                str9 = str8;
                str10 = str7;
                objB0 = enumU;
            } else if (i2 == 4) {
                str5 = bt3.U;
                str6 = (String) bt3.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) bt3.S;
                et5 = (ET2) bt3.R;
                Gg3.i(objB0);
                str7 = str5;
                str8 = str6;
                et6 = et5;
                bt3.R = str8;
                bt3.S = str7;
                bt3.T = et6;
                bt3.U = null;
                bt3.Y = 5;
                enumU = et6.U(mayaAccessibilityService3, str7, 4000L, true, bt3);
                if (enumU == xu) {
                    return xu;
                }
                str9 = str8;
                str10 = str7;
                objB0 = enumU;
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                et6 = (ET2) bt3.T;
                str10 = (String) bt3.S;
                str9 = (String) bt3.R;
                Gg3.i(objB0);
            }
            enumC8978xP2 = (EnumC8978xP2) objB0;
            et6.getClass();
            if (enumC8978xP2 == null) {
                return g(et6, enumC8978xP2, null, null, "message", null, null, 54);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C7324rE0.E(str10);
            return new SS2(AbstractC6079mb1.e("Message sent to ", str9, " on WhatsApp."), 4, str9);
        }
        Gg3.i(objB0);
        ZS2 zs2 = new ZS2(mayaAccessibilityService, this, 20);
        bt3.R = this;
        bt3.S = mayaAccessibilityService;
        bt3.T = str;
        bt3.U = str2;
        bt3.V = z;
        bt3.Y = 1;
        MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
        objB0 = mayaAccessibilityService.b0(5000L, 250L, zs2, bt3);
        if (objB0 == xu) {
            return xu;
        }
        str3 = str2;
        z2 = z;
        mayaAccessibilityService2 = mayaAccessibilityService;
        str4 = str;
        et2 = this;
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) objB0;
        if (accessibilityNodeInfo == null) {
            return g(et2, EnumC8978xP2.NO_MESSAGE_BOX, null, str4, null, null, null, 58);
        }
        if (z2) {
            EnumC7067qG2 enumC7067qG2 = str3.length() > 120 ? EnumC7067qG2.Q : EnumC7067qG2.P;
            bt3.R = et2;
            bt3.S = mayaAccessibilityService2;
            bt3.T = str4;
            bt3.U = str3;
            bt3.Y = 2;
            objB0 = mayaAccessibilityService2.a0(accessibilityNodeInfo, str3, enumC7067qG2, bt3);
            if (objB0 == xu) {
                return xu;
            }
            str5 = str3;
            str6 = str4;
            mayaAccessibilityService3 = mayaAccessibilityService2;
            et4 = et2;
            zQ = ((Boolean) objB0).booleanValue();
            et3 = et4;
        } else {
            mayaAccessibilityService2.getClass();
            zQ = MayaAccessibilityService.Q(accessibilityNodeInfo, str3);
            str5 = str3;
            str6 = str4;
            mayaAccessibilityService3 = mayaAccessibilityService2;
            et3 = et2;
        }
        if (!zQ) {
            return g(et3, EnumC8978xP2.TEXT_NOT_TYPED, null, str6, null, null, null, 58);
        }
        bt3.R = et3;
        bt3.S = mayaAccessibilityService3;
        bt3.T = str6;
        bt3.U = str5;
        bt3.Y = 3;
        if (R03.b(400L, bt3) == xu) {
            return xu;
        }
        et5 = et3;
        P42 p44 = P42.a;
        bt3.R = et5;
        bt3.S = mayaAccessibilityService3;
        bt3.T = str6;
        bt3.U = str5;
        bt3.Y = 4;
        P42.k("wa_text", str6, bt3);
        if (UG2.a == xu) {
            return xu;
        }
        str7 = str5;
        str8 = str6;
        et6 = et5;
        bt3.R = str8;
        bt3.S = str7;
        bt3.T = et6;
        bt3.U = null;
        bt3.Y = 5;
        enumU = et6.U(mayaAccessibilityService3, str7, 4000L, true, bt3);
        if (enumU == xu) {
            return xu;
        }
        str9 = str8;
        str10 = str7;
        objB0 = enumU;
        enumC8978xP2 = (EnumC8978xP2) objB0;
        et6.getClass();
        if (enumC8978xP2 == null) {
            return g(et6, enumC8978xP2, null, null, "message", null, null, 54);
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
        C7324rE0.E(str10);
        return new SS2(AbstractC6079mb1.e("Message sent to ", str9, " on WhatsApp."), 4, str9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) {
        C3370cT2 c3370cT2;
        ET2 et2;
        if (interfaceC4174fU instanceof C3370cT2) {
            c3370cT2 = (C3370cT2) interfaceC4174fU;
            int i = c3370cT2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3370cT2.U = i - Integer.MIN_VALUE;
            } else {
                c3370cT2 = new C3370cT2(this, interfaceC4174fU);
            }
        } else {
            c3370cT2 = new C3370cT2(this, interfaceC4174fU);
        }
        Object objA = c3370cT2.S;
        XU xu = XU.O;
        int i2 = c3370cT2.U;
        if (i2 == 0) {
            Gg3.i(objA);
            c3370cT2.R = this;
            c3370cT2.U = 1;
            objA = C3775e.a.a(2500L, c3370cT2);
            if (objA == xu) {
                return xu;
            }
            et2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            et2 = c3370cT2.R;
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            return null;
        }
        return et2.v(mayaAccessibilityService);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f0(MayaAccessibilityService mayaAccessibilityService, String str, InterfaceC4174fU interfaceC4174fU) {
        CT2 ct2;
        if (interfaceC4174fU instanceof CT2) {
            ct2 = (CT2) interfaceC4174fU;
            int i = ct2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                ct2.V = i - Integer.MIN_VALUE;
            } else {
                ct2 = new CT2(this, interfaceC4174fU);
            }
        } else {
            ct2 = new CT2(this, interfaceC4174fU);
        }
        Object objB0 = ct2.T;
        XU xu = XU.O;
        int i2 = ct2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = ct2.S;
                mayaAccessibilityService = ct2.R;
                Gg3.i(objB0);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objB0);
            }
            return Boolean.TRUE;
        }
        Gg3.i(objB0);
        ZS2 zs2 = new ZS2(mayaAccessibilityService, this, 21);
        ct2.R = mayaAccessibilityService;
        ct2.S = str;
        ct2.V = 1;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        objB0 = mayaAccessibilityService.b0(2500L, 250L, zs2, ct2);
        if (objB0 == xu) {
            return xu;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) objB0;
        if (accessibilityNodeInfo == null) {
            return Boolean.FALSE;
        }
        mayaAccessibilityService.getClass();
        if (!MayaAccessibilityService.Q(accessibilityNodeInfo, str)) {
            return Boolean.FALSE;
        }
        ct2.R = null;
        ct2.S = null;
        ct2.V = 2;
        if (R03.b(300L, ct2) == xu) {
            return xu;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        DT2 dt2;
        if (interfaceC4174fU instanceof DT2) {
            dt2 = (DT2) interfaceC4174fU;
            int i = dt2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                dt2.U = i - Integer.MIN_VALUE;
            } else {
                dt2 = new DT2(this, interfaceC4174fU);
            }
        } else {
            dt2 = new DT2(this, interfaceC4174fU);
        }
        Object obj = dt2.S;
        XU xu = XU.O;
        int i2 = dt2.U;
        boolean z = true;
        if (i2 == 0) {
            Gg3.i(obj);
            dt2.R = mayaAccessibilityService;
            dt2.U = 1;
            if (R03.b(1200L, dt2) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaAccessibilityService = dt2.R;
            Gg3.i(obj);
        }
        List listM = mayaAccessibilityService.m("Retry");
        if (listM.isEmpty()) {
            z = false;
        } else {
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                if (MayaAccessibilityService.A((AccessibilityNodeInfo) it.next()).equalsIgnoreCase("Retry")) {
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final AccessibilityNodeInfo h(MayaAccessibilityService mayaAccessibilityService) {
        Object next;
        String string;
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/send", mayaAccessibilityService);
        if (accessibilityNodeInfoE != null && !o(accessibilityNodeInfoE)) {
            return accessibilityNodeInfoE;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE2 = AbstractC8442vP2.e(this, ":id/send_container", mayaAccessibilityService);
        if (accessibilityNodeInfoE2 != null && !o(accessibilityNodeInfoE2) && !l(this, accessibilityNodeInfoE2, 0)) {
            return accessibilityNodeInfoE2;
        }
        Iterator it = mayaAccessibilityService.i(C7091qM2.s0).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!o((AccessibilityNodeInfo) next)));
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        AccessibilityNodeInfo accessibilityNodeInfoQ = mayaAccessibilityService.q("android:id/button1");
        if (accessibilityNodeInfoQ == null) {
            return null;
        }
        CharSequence text = accessibilityNodeInfoQ.getText();
        if (AbstractC8011tn2.n((text == null || (string = text.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString(), "Send")) {
            return accessibilityNodeInfoQ;
        }
        return null;
    }

    public final String k() {
        PackageManager packageManager = this.a.getPackageManager();
        if (!this.b || packageManager.getLaunchIntentForPackage("com.whatsapp.w4b") == null) {
            return ((this.b || packageManager.getLaunchIntentForPackage("com.whatsapp") == null) && packageManager.getLaunchIntentForPackage("com.whatsapp") == null && packageManager.getLaunchIntentForPackage("com.whatsapp.w4b") != null) ? "com.whatsapp.w4b" : "com.whatsapp";
        }
        return "com.whatsapp.w4b";
    }

    public final boolean m(MayaAccessibilityService mayaAccessibilityService) {
        return AbstractC2894ag3.b(mayaAccessibilityService.J(), k());
    }

    public final boolean p() {
        return this.a.getPackageManager().getLaunchIntentForPackage(k()) != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0079 -> B:28:0x007c). Please report as a decompilation issue!!! */
    public final Object q(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        C3638dT2 c3638dT2;
        ET2 et2;
        MayaAccessibilityService mayaAccessibilityService2;
        int i;
        int i2;
        UG2 ug2;
        if (interfaceC4174fU instanceof C3638dT2) {
            c3638dT2 = (C3638dT2) interfaceC4174fU;
            int i3 = c3638dT2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3638dT2.X = i3 - Integer.MIN_VALUE;
            } else {
                c3638dT2 = new C3638dT2(this, interfaceC4174fU);
            }
        } else {
            c3638dT2 = new C3638dT2(this, interfaceC4174fU);
        }
        Object obj = c3638dT2.V;
        XU xu = XU.O;
        int i4 = c3638dT2.X;
        if (i4 == 0) {
            Gg3.i(obj);
            et2 = this;
            mayaAccessibilityService2 = mayaAccessibilityService;
            i = 0;
            i2 = 4;
            ug2 = UG2.a;
            if (i < i2 || !AbstractC2894ag3.b(mayaAccessibilityService2.J(), et2.k()) || (et2.B(mayaAccessibilityService2).isEmpty() && et2.D(mayaAccessibilityService2) == null)) {
                return ug2;
            }
            mayaAccessibilityService2.performGlobalAction(1);
            c3638dT2.R = et2;
            c3638dT2.S = mayaAccessibilityService2;
            c3638dT2.T = i2;
            c3638dT2.U = i;
            c3638dT2.X = 1;
            if (R03.b(350L, c3638dT2) == xu) {
                return xu;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c3638dT2.U;
            i2 = c3638dT2.T;
            MayaAccessibilityService mayaAccessibilityService3 = c3638dT2.S;
            et2 = c3638dT2.R;
            Gg3.i(obj);
            mayaAccessibilityService2 = mayaAccessibilityService3;
        }
        i++;
        ug2 = UG2.a;
        return i < i2 ? ug2 : ug2;
    }

    public final RS2 r(String str, boolean z) {
        return g(this, z ? EnumC8978xP2.LEFT_UNSURE : EnumC8978xP2.LEFT, null, null, str, null, null, 54);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object s(long j, InterfaceC4174fU interfaceC4174fU) {
        C3905eT2 c3905eT2;
        ET2 et2;
        if (interfaceC4174fU instanceof C3905eT2) {
            c3905eT2 = (C3905eT2) interfaceC4174fU;
            int i = c3905eT2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3905eT2.V = i - Integer.MIN_VALUE;
            } else {
                c3905eT2 = new C3905eT2(this, interfaceC4174fU);
            }
        } else {
            c3905eT2 = new C3905eT2(this, interfaceC4174fU);
        }
        C3905eT2 c3905eT3 = c3905eT2;
        Object objA = c3905eT3.T;
        XU xu = XU.O;
        int i2 = c3905eT3.V;
        if (i2 != 0) {
            if (i2 == 1) {
                j = c3905eT3.S;
                et2 = c3905eT3.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        c3905eT3.R = this;
        c3905eT3.S = j;
        c3905eT3.V = 1;
        objA = C3775e.a.a(2500L, c3905eT3);
        if (objA == xu) {
            return xu;
        }
        et2 = this;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            return null;
        }
        ZS2 zs2 = new ZS2(et2, mayaAccessibilityService, 3);
        c3905eT3.R = null;
        c3905eT3.V = 2;
        objA = mayaAccessibilityService.b0(j, 250L, zs2, c3905eT3);
        return objA == xu ? xu : objA;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x048c A[PHI: r0 r2 r4 r6 r7 r8 r9 r10 r11 r14
  0x048c: PHI (r0v32 long) = (r0v39 long), (r0v39 long), (r0v41 long) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r2v22 boolean) = (r2v26 boolean), (r2v26 boolean), (r2v27 boolean) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r4v17 boolean) = (r4v23 boolean), (r4v23 boolean), (r4v25 boolean) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r6v23 java.lang.String) = (r6v31 java.lang.String), (r6v31 java.lang.String), (r6v33 java.lang.String) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r7v24 wP2) = (r7v30 wP2), (r7v30 wP2), (r7v32 wP2) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r8v10 int) = (r8v16 int), (r8v16 int), (r8v18 int) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r9v9 android.view.accessibility.AccessibilityNodeInfo) = 
  (r9v16 android.view.accessibility.AccessibilityNodeInfo)
  (r9v16 android.view.accessibility.AccessibilityNodeInfo)
  (r9v18 android.view.accessibility.AccessibilityNodeInfo)
 binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r10v23 java.lang.String) = (r10v28 java.lang.String), (r10v28 java.lang.String), (r10v30 java.lang.String) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r11v22 com.getmaya.android.automation.MayaAccessibilityService) = 
  (r11v27 com.getmaya.android.automation.MayaAccessibilityService)
  (r11v27 com.getmaya.android.automation.MayaAccessibilityService)
  (r11v29 com.getmaya.android.automation.MayaAccessibilityService)
 binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]
  0x048c: PHI (r14v19 ET2) = (r14v24 ET2), (r14v24 ET2), (r14v26 ET2) binds: [B:91:0x0404, B:93:0x0407, B:109:0x0484] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0588  */
    /* JADX WARN: Code duplicated, block: B:160:0x0597  */
    /* JADX WARN: Code duplicated, block: B:162:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:164:0x05bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:168:0x05f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:172:0x0603  */
    /* JADX WARN: Code duplicated, block: B:174:0x0627 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x0628  */
    /* JADX WARN: Code duplicated, block: B:77:0x037d  */
    /* JADX WARN: Code duplicated, block: B:79:0x038b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:81:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:83:0x03bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x03be  */
    /* JADX WARN: Code duplicated, block: B:87:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0402  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0474 -> B:108:0x0480). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x0628 -> B:176:0x062f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(com.getmaya.android.automation.MayaAccessibilityService r36, java.lang.String r37, boolean r38, boolean r39, defpackage.C50 r40, defpackage.EnumC8710wP2 r41, defpackage.InterfaceC4174fU r42) {
        /*
            Method dump skipped, instruction units count: 2076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ET2.t(com.getmaya.android.automation.MayaAccessibilityService, java.lang.String, boolean, boolean, C50, wP2, fU):java.lang.Object");
    }

    public final String v(MayaAccessibilityService mayaAccessibilityService) {
        String strJ;
        String string;
        CharSequence text;
        if (!AbstractC2894ag3.b(mayaAccessibilityService.J(), k()) || AbstractC8442vP2.e(this, ":id/entry", mayaAccessibilityService) == null) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/conversation_contact_name", mayaAccessibilityService);
        if (accessibilityNodeInfoE == null || (text = accessibilityNodeInfoE.getText()) == null || (strJ = text.toString()) == null) {
            strJ = j(mayaAccessibilityService.q(k().concat(":id/toolbar")));
        }
        if (strJ == null || (string = AbstractC5868ln2.s0(strJ).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object w(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C5511kT2 c5511kT2;
        ET2 et2;
        if (interfaceC4174fU instanceof C5511kT2) {
            c5511kT2 = (C5511kT2) interfaceC4174fU;
            int i = c5511kT2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5511kT2.W = i - Integer.MIN_VALUE;
            } else {
                c5511kT2 = new C5511kT2(this, interfaceC4174fU);
            }
        } else {
            c5511kT2 = new C5511kT2(this, interfaceC4174fU);
        }
        C5511kT2 c5511kT3 = c5511kT2;
        Object objA = c5511kT3.U;
        XU xu = XU.O;
        int i2 = c5511kT3.W;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c5511kT3.T;
                str = c5511kT3.S;
                et2 = c5511kT3.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        c5511kT3.R = this;
        c5511kT3.S = str;
        c5511kT3.T = z;
        c5511kT3.W = 1;
        objA = C3775e.a.a(2500L, c5511kT3);
        if (objA == xu) {
            return xu;
        }
        et2 = this;
        String str2 = str;
        boolean z2 = z;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            et2.getClass();
            return X();
        }
        EnumC8710wP2 enumC8710wP2 = EnumC8710wP2.T;
        c5511kT3.R = null;
        c5511kT3.S = null;
        c5511kT3.W = 2;
        objA = u(et2, mayaAccessibilityService, str2, z2, null, enumC8710wP2, c5511kT3, 24);
        return objA == xu ? xu : objA;
    }

    public final Object x(MayaAccessibilityService mayaAccessibilityService, C7922tT2 c7922tT2) {
        if (!AbstractC2894ag3.b(mayaAccessibilityService.J(), k())) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfoD = D(mayaAccessibilityService);
        if (accessibilityNodeInfoD != null) {
            return accessibilityNodeInfoD;
        }
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/menuitem_search", mayaAccessibilityService);
        if (accessibilityNodeInfoE == null) {
            accessibilityNodeInfoE = mayaAccessibilityService.o("Search");
        }
        if (accessibilityNodeInfoE == null) {
            return null;
        }
        mayaAccessibilityService.h(accessibilityNodeInfoE);
        return mayaAccessibilityService.b0(4000L, 250L, new ZS2(mayaAccessibilityService, this, 9), c7922tT2);
    }

    public final N92 y(MayaAccessibilityService mayaAccessibilityService, String str, boolean z) {
        Object string;
        int i = 0;
        boolean zB = AbstractC2894ag3.b(mayaAccessibilityService.J(), k());
        L92 l92 = L92.a;
        if (!zB) {
            return l92;
        }
        ArrayList arrayListA = A(mayaAccessibilityService, z);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            CharSequence text = ((AccessibilityNodeInfo) it.next()).getText();
            string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            arrayList.add(string);
        }
        String strM = AbstractC6652oi3.m(str);
        if (strM.length() == 0) {
            return l92;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList2.add(new C5911ly1(Integer.valueOf(i2), AbstractC5868ln2.s0((String) obj).toString()));
            i2 = i3;
        }
        ArrayList<C5911ly1> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            C5911ly1 c5911ly1 = (C5911ly1) obj2;
            if (((CharSequence) c5911ly1.P).length() > 0) {
                List list = UT2.a;
                if (!UT2.b((String) c5911ly1.P)) {
                    arrayList3.add(obj2);
                }
            }
        }
        for (Object obj3 : arrayList3) {
            List listD0 = AbstractC5868ln2.d0(((String) ((C5911ly1) obj3).P).toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', 160}, 0, 6);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : listD0) {
                if (((String) obj4).length() > 0) {
                    arrayList4.add(obj4);
                }
            }
            if (AbstractC6552oM.Q(arrayList4, " ", null, null, null, 62).equals(strM)) {
                string = obj3;
                break;
            }
        }
        C5911ly1 c5911ly2 = (C5911ly1) string;
        if (c5911ly2 != null) {
            return new M92((String) c5911ly2.P, ((Number) c5911ly2.O).intValue(), true);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        for (C5911ly1 c5911ly3 : arrayList3) {
            int iIntValue = ((Number) c5911ly3.O).intValue();
            String str2 = (String) c5911ly3.P;
            if (hashSet.add(AbstractC6652oi3.m(str2))) {
                float fK = AbstractC3969eh3.c(str2, str) ? 2.0f : Z93.k(new C7131qW2(str, 7), str2);
                if (fK >= 0.7f) {
                    arrayList5.add(new C7866tF2(Integer.valueOf(iIntValue), str2, Float.valueOf(fK)));
                }
            }
        }
        int size = arrayList5.size();
        if (size == 0) {
            return l92;
        }
        if (size == 1) {
            C7866tF2 c7866tF2 = (C7866tF2) arrayList5.get(0);
            return new M92((String) c7866tF2.P, ((Number) c7866tF2.O).intValue(), false);
        }
        List listK0 = AbstractC6552oM.k0(arrayList5, new O92(i));
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(listK0, 10));
        Iterator it2 = listK0.iterator();
        while (it2.hasNext()) {
            arrayList6.add((String) ((C7866tF2) it2.next()).P);
        }
        return new K92(AbstractC6552oM.l0(arrayList6, 4));
    }

    public final String z(MayaAccessibilityService mayaAccessibilityService) {
        CharSequence text;
        AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(this, ":id/recipients", mayaAccessibilityService);
        if (accessibilityNodeInfoE == null || (text = accessibilityNodeInfoE.getText()) == null) {
            return null;
        }
        return text.toString();
    }
}
