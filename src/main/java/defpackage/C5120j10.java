package defpackage;

import android.speech.tts.Voice;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: j10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5120j10 extends HH0 implements InterfaceC0139Bi0 {
    public static final C5120j10 Q = new C5120j10(1, 0);
    public static final C5120j10 R = new C5120j10(1, 1);
    public static final C5120j10 S = new C5120j10(1, 2);
    public static final C5120j10 T = new C5120j10(1, 3);
    public static final C5120j10 U = new C5120j10(1, 4);
    public static final C5120j10 V = new C5120j10(1, 5);
    public static final C5120j10 W = new C5120j10(1, 6);
    public static final C5120j10 X = new C5120j10(1, 7);
    public static final C5120j10 Y = new C5120j10(1, 8);
    public static final C5120j10 Z = new C5120j10(1, 9);
    public static final C5120j10 a0 = new C5120j10(1, 10);
    public static final C5120j10 b0 = new C5120j10(1, 11);
    public static final C5120j10 c0 = new C5120j10(1, 12);
    public static final C5120j10 d0 = new C5120j10(1, 13);
    public static final C5120j10 e0 = new C5120j10(1, 14);
    public static final C5120j10 f0 = new C5120j10(1, 15);
    public static final C5120j10 g0 = new C5120j10(1, 16);
    public static final C5120j10 h0 = new C5120j10(1, 17);
    public static final C5120j10 i0 = new C5120j10(1, 18);
    public static final C5120j10 j0 = new C5120j10(1, 19);
    public static final C5120j10 k0 = new C5120j10(1, 20);
    public static final C5120j10 l0 = new C5120j10(1, 21);
    public static final C5120j10 m0 = new C5120j10(1, 22);
    public static final C5120j10 n0 = new C5120j10(1, 23);
    public static final C5120j10 o0 = new C5120j10(1, 24);
    public static final C5120j10 p0 = new C5120j10(1, 25);
    public static final C5120j10 q0 = new C5120j10(1, 26);
    public static final C5120j10 r0 = new C5120j10(1, 27);
    public static final C5120j10 s0 = new C5120j10(1, 28);
    public static final C5120j10 t0 = new C5120j10(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5120j10(int i, int i2) {
        super(i);
        this.P = i2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:176:0x01fc A[SYNTHETIC] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String string;
        List list;
        Iterator it;
        String strG = "";
        String strReplace = null;
        switch (this.P) {
            case 0:
                return AbstractC8070u13.c(AbstractC8070u13.g((String) obj));
            case 1:
                return (CharSequence) ((C5911ly1) obj).P;
            case 2:
                return (CharSequence) ((C5911ly1) obj).P;
            case 3:
                return "• ".concat((String) obj);
            case 4:
                return AbstractC9162y53.a();
            case 5:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder(str.length());
                String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                boolean z = true;
                for (int i = 0; i < length; i++) {
                    char cCharAt = lowerCase.charAt(i);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        sb.append(cCharAt);
                        z = false;
                    } else if (!z) {
                        sb.append(' ');
                        z = true;
                    }
                }
                return AbstractC6494o8.l(sb);
            case 6:
                return Boolean.TRUE;
            case 7:
                float fFloatValue = ((Number) obj).floatValue();
                float f = AbstractC7203qm1.a;
                return Float.valueOf(fFloatValue * 0.5f);
            case 8:
                C7647sS c7647sS = (C7647sS) obj;
                String str2 = c7647sS.c;
                return "- " + c7647sS.a + (str2.length() != 0 ? AbstractC6079mb1.e(" (", str2, ")") : "") + ": " + c7647sS.b;
            case 9:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 10:
                return UG2.a;
            case 11:
                long j = ((BE2) obj).a;
                return new C0118Bd(BE2.b(j), BE2.c(j));
            case 12:
                C0118Bd c0118Bd = (C0118Bd) obj;
                return new BE2(Ub3.a(c0118Bd.a, c0118Bd.b));
            case TYPE_UINT32_VALUE:
                return Ea3.f(0.0f, 0.0f, null, 7);
            case TYPE_ENUM_VALUE:
                long j2 = ((C3568dC0) obj).a;
                return new C3568dC0(Mf3.a(0, 0));
            case TYPE_SFIXED32_VALUE:
                ((Number) obj).intValue();
                return 0;
            case 16:
                long j3 = ((C3568dC0) obj).a;
                return new C3568dC0(Mf3.a(0, 0));
            case TYPE_SINT32_VALUE:
                ((Number) obj).intValue();
                return 0;
            case TYPE_SINT64_VALUE:
                return AbstractC3545d70.c;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Map.Entry entry = (Map.Entry) obj;
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                List list2 = AbstractC7561s70.a;
                String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                StringBuilder sb2 = new StringBuilder();
                int length2 = lowerCase2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char cCharAt2 = lowerCase2.charAt(i2);
                    if (('a' <= cCharAt2 && cCharAt2 < '{') || ('0' <= cCharAt2 && cCharAt2 < ':')) {
                        sb2.append(cCharAt2);
                    }
                }
                String string2 = sb2.toString();
                if (string2.length() != 0) {
                    List list3 = AbstractC7561s70.a;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC5868ln2.x(string2, (String) it2.next(), false)) {
                            }
                        }
                        if (AbstractC7561s70.c.contains(string2)) {
                            string = AbstractC5868ln2.s0(str4).toString();
                            if (string.length() != 0) {
                                if (string.length() > 48) {
                                    string = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(48, string)).toString(), "…");
                                }
                                strReplace = string.replace('\n', ' ').replace('\r', ' ');
                            }
                        } else {
                            list = AbstractC7561s70.b;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                    }
                                } while (!AbstractC5868ln2.x(string2, (String) it.next(), false));
                                string = AbstractC5868ln2.s0(str4).toString();
                                if (string.length() != 0) {
                                    if (string.length() > 48) {
                                        string = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(48, string)).toString(), "…");
                                    }
                                    strReplace = string.replace('\n', ' ').replace('\r', ' ');
                                }
                            }
                        }
                    } else if (AbstractC7561s70.c.contains(string2)) {
                        string = AbstractC5868ln2.s0(str4).toString();
                        if (string.length() != 0) {
                            if (string.length() > 48) {
                                string = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(48, string)).toString(), "…");
                            }
                            strReplace = string.replace('\n', ' ').replace('\r', ' ');
                        }
                    } else {
                        list = AbstractC7561s70.b;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (!AbstractC5868ln2.x(string2, (String) it.next(), false));
                            string = AbstractC5868ln2.s0(str4).toString();
                            if (string.length() != 0) {
                                if (string.length() > 48) {
                                    string = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(48, string)).toString(), "…");
                                }
                                strReplace = string.replace('\n', ' ').replace('\r', ' ');
                            }
                        } else {
                            it = list.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (!AbstractC5868ln2.x(string2, (String) it.next(), false));
                            string = AbstractC5868ln2.s0(str4).toString();
                            if (string.length() != 0) {
                                if (string.length() > 48) {
                                    string = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(48, string)).toString(), "…");
                                }
                                strReplace = string.replace('\n', ' ').replace('\r', ' ');
                            }
                        }
                    }
                }
                return strReplace == null ? str3.concat("=…") : NK.g(str3, "=", strReplace);
            case 20:
                return Boolean.valueOf(((C6758p70) obj).j);
            case 21:
                return Long.valueOf(((C6758p70) obj).a);
            case 22:
                return Boolean.valueOf(!((C6758p70) obj).j);
            case 23:
                C8479vZ c8479vZ = (C8479vZ) obj;
                String string3 = AbstractC5868ln2.s0(c8479vZ.b).toString();
                strReplace = string3.length() != 0 ? string3 : null;
                int iOrdinal = c8479vZ.a.ordinal();
                int i3 = c8479vZ.c;
                switch (iOrdinal) {
                    case 0:
                        if (i3 >= 0 && i3 < 101) {
                            strG = AbstractC1329Mu.g(", ", i3, " percent");
                        }
                        return AbstractC1329Mu.h("charger laga diya gaya hai", strG);
                    case 1:
                        if (i3 >= 0 && i3 < 101) {
                            strG = AbstractC1329Mu.g(", ", i3, " percent");
                        }
                        return AbstractC1329Mu.h("charger nikal diya gaya hai", strG);
                    case 2:
                        return "battery 100% full ho chuki hai, charger lagi hui hai";
                    case 3:
                        return AbstractC1329Mu.g("battery sirf ", i3, "% bachi hai aur charger nahi laga");
                    case 4:
                        return AbstractC1329Mu.g("battery critical hai, sirf ", i3, "% bacha, phone band ho sakta hai");
                    case 5:
                        return "battery saver on ho gaya";
                    case 6:
                        return "battery saver off ho gaya";
                    case 7:
                        return "wired headphone lag gaya";
                    case 8:
                        return "wired headphone nikal gaya";
                    case 9:
                        if (strReplace == null) {
                            strReplace = "(naam nahi mila)";
                        }
                        return AbstractC6079mb1.e("bluetooth device ", strReplace, " connect ho gaya");
                    case 10:
                        if (strReplace == null) {
                            strReplace = "(naam nahi mila)";
                        }
                        return AbstractC6079mb1.e("bluetooth device ", strReplace, " disconnect ho gaya");
                    case 11:
                        return "wi-fi se connect ho gaya";
                    case 12:
                        return "wi-fi chala gaya, ab mobile data hai";
                    case TYPE_UINT32_VALUE:
                        return "airplane mode on ho gaya";
                    case TYPE_ENUM_VALUE:
                        return "airplane mode off ho gaya";
                    case TYPE_SFIXED32_VALUE:
                        return "phone silent/vibrate pe chala gaya";
                    case 16:
                        return "phone ka ringer wapas on ho gaya";
                    case TYPE_SINT32_VALUE:
                        if (strReplace == null) {
                            strReplace = "naam nahi mila";
                        }
                        return "nayi app install hui: ".concat(strReplace);
                    case TYPE_SINT64_VALUE:
                        if (strReplace == null) {
                            strReplace = "naam nahi mila";
                        }
                        return "app uninstall hui: ".concat(strReplace);
                    default:
                        throw new C6288nN();
                }
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC2894ag3.b(((Voice) obj).getLocale().getCountry(), "IN") ? 1 : 0;
            case 25:
                return Integer.valueOf(((Voice) obj).getQuality());
            case 26:
                return AbstractC5868ln2.x(((Voice) obj).getName().toLowerCase(Locale.ROOT), "female", false) ? 1 : 0;
            case 27:
                return ((D70) obj).P;
            case 28:
                return ((D70) obj).P;
            default:
                return ((D70) obj).P;
        }
    }
}
