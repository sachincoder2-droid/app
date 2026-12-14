package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Vb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2191Vb1 implements InterfaceC3035bC2 {
    public static final List e = AbstractC6820pM.i("page", "section", "screen", "setting", "name");
    public static final List f = AbstractC6820pM.i("on", "enabled", "state");
    public static final Set g = B52.i("maya", "default", "reset", "wapas maya", "original", "purana naam");
    public static final Map h = PU0.g(new C5911ly1("hinglish", AbstractC6820pM.i("hinglish", "hindi english", "mix")), new C5911ly1("hi", AbstractC6820pM.i("hindi", "shuddh hindi")), new C5911ly1("en", AbstractC6820pM.i("english", "angrezi", "angreji")), new C5911ly1("bn", AbstractC6820pM.i("bangla", "bengali", "bangali")), new C5911ly1("bn_bd", AbstractC6820pM.i("bangladesh", "bangladeshi bangla")), new C5911ly1("raj", AbstractC6820pM.i("marwadi", "marwari", "rajasthani")), new C5911ly1("bgc", AbstractC6820pM.i("haryanvi", "hariyanvi")), new C5911ly1("bho", Collections.singletonList("bhojpuri")), new C5911ly1("ur", Collections.singletonList("urdu")), new C5911ly1("fa", AbstractC6820pM.i("farsi", "persian", "irani")), new C5911ly1("fa_af", AbstractC6820pM.i("dari", "afghani")), new C5911ly1("pa", AbstractC6820pM.i("punjabi", "panjabi")), new C5911ly1("as", AbstractC6820pM.i("assamese", "asamiya")), new C5911ly1("ne", Collections.singletonList("nepali")), new C5911ly1("or", AbstractC6820pM.i("odia", "oriya")));
    public static final Map i = PU0.g(new C5911ly1("clay_navy", AbstractC6820pM.i("dark", "dark mode", "kaala", "andhera")), new C5911ly1("clay_day", AbstractC6820pM.i("light", "light mode", "safed", "white", "default")));
    public static final Map j = PU0.g(new C5911ly1("compact", AbstractC6820pM.i("chhota", "small", "chota")), new C5911ly1("normal", AbstractC6820pM.i("normal", "default", "medium")), new C5911ly1("large", AbstractC6820pM.i("bada", "big", "large")), new C5911ly1("larger", AbstractC6820pM.i("aur bada", "bahut bada", "extra large", "sabse bada")));
    public final Context a;
    public final InterfaceC0035Ai0 b;
    public final List c = Collections.singletonList("maya_settings");
    public final C3639dU d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    public C2191Vb1(Context context, C8103u81 c8103u81) {
        this.a = context;
        this.b = c8103u81;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x012a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:74:0x0136  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0165  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final Object d(C2191Vb1 c2191Vb1, String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0944Jb1 c0944Jb1;
        String str2;
        JSONObject jSONObjectR;
        String str3;
        C7954tb1 c7954tb1;
        Object next;
        C0320Db1 c0320Db1;
        List listM;
        C7954tb1 c7954tb2;
        C0320Db1 c0320Db2;
        C2191Vb1 c2191Vb2 = c2191Vb1;
        c2191Vb1.getClass();
        if (interfaceC4174fU instanceof C0944Jb1) {
            c0944Jb1 = (C0944Jb1) interfaceC4174fU;
            int i2 = c0944Jb1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0944Jb1.W = i2 - Integer.MIN_VALUE;
            } else {
                c0944Jb1 = new C0944Jb1(c2191Vb2, interfaceC4174fU);
            }
        } else {
            c0944Jb1 = new C0944Jb1(c2191Vb2, interfaceC4174fU);
        }
        Object objJ = c0944Jb1.U;
        XU xu = XU.O;
        int i3 = c0944Jb1.W;
        String strE = "";
        if (i3 == 0) {
            Gg3.i(objJ);
            if (str.length() == 0) {
                c0944Jb1.W = 1;
                objJ = c2191Vb2.j(c0944Jb1);
                if (objJ == xu) {
                    return xu;
                }
                return objJ;
            }
            C7954tb1 c7954tb1B = AbstractC0216Cb1.b(str);
            if (c7954tb1B == null) {
                JSONObject jSONObjectQ = q(str);
                if (jSONObjectQ == null) {
                    jSONObjectQ = r(str);
                }
                return jSONObjectQ;
            }
            String str4 = c7954tb1B.g;
            if (str4 != null) {
                Iterator it = AbstractC0216Cb1.q.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((C6615ob1) next).a, str4));
                C6615ob1 c6615ob1 = (C6615ob1) next;
                str2 = c6615ob1 != null ? c6615ob1.b : null;
                if (str2 == null) {
                    str2 = "Settings";
                }
            } else {
                str2 = "Settings";
            }
            C5009ib1 c5009ib1 = C5009ib1.b;
            G03 g03 = c7954tb1B.e;
            if (AbstractC2894ag3.b(g03, c5009ib1) ? true : g03 instanceof C5811lb1 ? true : g03 instanceof C4741hb1) {
                jSONObjectR = null;
            } else {
                boolean zB = AbstractC2894ag3.b(g03, C5009ib1.c);
                String str5 = c7954tb1B.b;
                if (zB) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str5, " ", str2, " me dikhti aur badalti hai — awaaz se nahi. User dekhna chahe to action=open se wo page khol do."), true);
                } else if (g03 instanceof C5543kb1) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", ((C5543kb1) g03).b, true);
                } else {
                    if (!(g03 instanceof C5275jb1)) {
                        throw new C6288nN();
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str5, " `", ((C5275jb1) g03).b, "` tool ki setting hai — wahi tool (run_tool se) dekhta aur badalta hai."), true);
                }
            }
            if (jSONObjectR != null) {
                return jSONObjectR;
            }
            c0944Jb1.R = c2191Vb2;
            str3 = str;
            c0944Jb1.S = str3;
            c0944Jb1.T = c7954tb1B;
            c0944Jb1.W = 2;
            Object objG = c2191Vb2.g(c7954tb1B, c0944Jb1);
            if (objG == xu) {
                return xu;
            }
            c7954tb1 = c7954tb1B;
            objJ = objG;
            c0320Db1 = (C0320Db1) objJ;
            if (c0320Db1 == null) {
                c2191Vb2.getClass();
                return r(str3);
            }
            if (c7954tb1.d == 2) {
                c0944Jb1.R = c7954tb1;
                c0944Jb1.S = c0320Db1;
                c0944Jb1.T = null;
                c0944Jb1.W = 3;
                listM = c2191Vb2.m(c7954tb1);
                if (listM == xu) {
                    return xu;
                }
                c7954tb2 = c7954tb1;
                objJ = listM;
                c0320Db2 = c0320Db1;
                List list = (List) objJ;
                strE = AbstractC6079mb1.e("\nChoices: ", AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.Z, 30), list.size() > 14 ? " …" : "");
                c0320Db1 = c0320Db2;
                c7954tb1 = c7954tb2;
            }
        } else {
            if (i3 == 1) {
                Gg3.i(objJ);
                return objJ;
            }
            if (i3 == 2) {
                C7954tb1 c7954tb3 = c0944Jb1.T;
                str3 = (String) c0944Jb1.S;
                C2191Vb1 c2191Vb3 = (C2191Vb1) c0944Jb1.R;
                Gg3.i(objJ);
                c7954tb1 = c7954tb3;
                c2191Vb2 = c2191Vb3;
                c0320Db1 = (C0320Db1) objJ;
                if (c0320Db1 == null) {
                    c2191Vb2.getClass();
                    return r(str3);
                }
                if (c7954tb1.d == 2) {
                    c0944Jb1.R = c7954tb1;
                    c0944Jb1.S = c0320Db1;
                    c0944Jb1.T = null;
                    c0944Jb1.W = 3;
                    listM = c2191Vb2.m(c7954tb1);
                    if (listM == xu) {
                        return xu;
                    }
                    c7954tb2 = c7954tb1;
                    objJ = listM;
                    c0320Db2 = c0320Db1;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0320Db2 = (C0320Db1) c0944Jb1.S;
                c7954tb2 = (C7954tb1) c0944Jb1.R;
                Gg3.i(objJ);
            }
            List list2 = (List) objJ;
            strE = AbstractC6079mb1.e("\nChoices: ", AbstractC6552oM.Q(AbstractC6552oM.l0(list2, 14), ", ", null, null, C9557za1.Z, 30), list2.size() > 14 ? " …" : "");
            c0320Db1 = c0320Db2;
            c7954tb1 = c7954tb2;
        }
        String str6 = c7954tb1.b;
        String str7 = c0320Db1.b;
        StringBuilder sbI = AbstractC6079mb1.i(str6, " (");
        AbstractC0707Gu0.p(sbI, c7954tb1.a, ") abhi: ", str7, ".");
        sbI.append(strE);
        return AbstractC0094Ax.r("success", "message", sbI.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object e(C2191Vb1 c2191Vb1, String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1255Mb1 c1255Mb1;
        C6615ob1 c6615ob1;
        JSONObject jSONObjectR;
        c2191Vb1.getClass();
        if (interfaceC4174fU instanceof C1255Mb1) {
            c1255Mb1 = (C1255Mb1) interfaceC4174fU;
            int i2 = c1255Mb1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1255Mb1.U = i2 - Integer.MIN_VALUE;
            } else {
                c1255Mb1 = new C1255Mb1(c2191Vb1, interfaceC4174fU);
            }
        } else {
            c1255Mb1 = new C1255Mb1(c2191Vb1, interfaceC4174fU);
        }
        Object obj = c1255Mb1.S;
        Enum r3 = XU.O;
        int i3 = c1255Mb1.U;
        if (i3 == 0) {
            Gg3.i(obj);
            List list = AbstractC0216Cb1.a;
            C6615ob1 c6615ob1C = AbstractC0216Cb1.c(str.length() == 0 ? "settings" : str);
            if (c6615ob1C == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str, "' naam ka Maya ka koi page nahi mila. Kuch pages: ", AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC0216Cb1.q, 12), ", ", null, null, C9557za1.b0, 30), "."), false);
                if (AbstractC8011tn2.o("not_found")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "not_found");
                return jSONObjectR2;
            }
            c1255Mb1.R = c6615ob1C;
            c1255Mb1.U = 1;
            Enum enumP = c2191Vb1.p(c6615ob1C.a, c1255Mb1);
            if (enumP == r3) {
                return r3;
            }
            obj = enumP;
            c6615ob1 = c6615ob1C;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6615ob1 = c1255Mb1.R;
            Gg3.i(obj);
        }
        int iOrdinal = ((EnumC0424Eb1) obj).ordinal();
        if (iOrdinal == 0) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(c6615ob1.b, " screen pe khul gaya. User wahan dekh sakte hain; badalna ho to batao."), true);
        } else if (iOrdinal == 1) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Phone abhi locked hai (ya screen band hai), isliye page nahi khola. User phone unlock kare, phir dobara bolo.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
        } else {
            if (iOrdinal != 2) {
                throw new C6288nN();
            }
            String str2 = c6615ob1.b;
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str2, " screen pe nahi khul paaya (Android ne app ko saamne aane nahi diya). User ko bolo Maya app khole aur ", str2, " me jaaye. 'Khul gaya' mat bolna."), false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR.put("_reason", "blocked_by_os");
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0378  */
    /* JADX WARN: Code duplicated, block: B:104:0x03af  */
    /* JADX WARN: Code duplicated, block: B:107:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:108:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:113:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:116:0x0403  */
    /* JADX WARN: Code duplicated, block: B:117:0x040c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0414  */
    /* JADX WARN: Code duplicated, block: B:121:0x0419  */
    /* JADX WARN: Code duplicated, block: B:123:0x041c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x041e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0444  */
    /* JADX WARN: Code duplicated, block: B:130:0x045e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0465  */
    /* JADX WARN: Code duplicated, block: B:133:0x046f  */
    /* JADX WARN: Code duplicated, block: B:138:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:143:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:146:0x04de  */
    /* JADX WARN: Code duplicated, block: B:148:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:149:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:150:0x0504  */
    /* JADX WARN: Code duplicated, block: B:153:0x0516  */
    /* JADX WARN: Code duplicated, block: B:155:0x051c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0520  */
    /* JADX WARN: Code duplicated, block: B:158:0x0523  */
    /* JADX WARN: Code duplicated, block: B:161:0x053a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0545  */
    /* JADX WARN: Code duplicated, block: B:164:0x0562  */
    /* JADX WARN: Code duplicated, block: B:167:0x056e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0578  */
    /* JADX WARN: Code duplicated, block: B:173:0x0594 A[LOOP:4: B:168:0x0572->B:173:0x0594, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x059b  */
    /* JADX WARN: Code duplicated, block: B:178:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:181:0x05af  */
    /* JADX WARN: Code duplicated, block: B:184:0x05c6 A[LOOP:3: B:179:0x05a9->B:184:0x05c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:188:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:189:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:192:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:195:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:200:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:203:0x0603  */
    /* JADX WARN: Code duplicated, block: B:206:0x060d  */
    /* JADX WARN: Code duplicated, block: B:212:0x062e  */
    /* JADX WARN: Code duplicated, block: B:233:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:235:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:236:0x06c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:239:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:242:0x06db  */
    /* JADX WARN: Code duplicated, block: B:243:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:245:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:246:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:249:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:251:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:253:0x070c  */
    /* JADX WARN: Code duplicated, block: B:255:0x0717 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x0719  */
    /* JADX WARN: Code duplicated, block: B:257:0x071c  */
    /* JADX WARN: Code duplicated, block: B:260:0x0723  */
    /* JADX WARN: Code duplicated, block: B:261:0x0726  */
    /* JADX WARN: Code duplicated, block: B:263:0x0729  */
    /* JADX WARN: Code duplicated, block: B:264:0x072f  */
    /* JADX WARN: Code duplicated, block: B:267:0x0735  */
    /* JADX WARN: Code duplicated, block: B:269:0x073b  */
    /* JADX WARN: Code duplicated, block: B:271:0x074a  */
    /* JADX WARN: Code duplicated, block: B:273:0x074e  */
    /* JADX WARN: Code duplicated, block: B:274:0x0750  */
    /* JADX WARN: Code duplicated, block: B:278:0x077d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0788  */
    /* JADX WARN: Code duplicated, block: B:282:0x078b  */
    /* JADX WARN: Code duplicated, block: B:286:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:287:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:289:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:291:0x07d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:293:0x07da  */
    /* JADX WARN: Code duplicated, block: B:297:0x0808  */
    /* JADX WARN: Code duplicated, block: B:298:0x080d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0815 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x0817  */
    /* JADX WARN: Code duplicated, block: B:304:0x0835  */
    /* JADX WARN: Code duplicated, block: B:305:0x0838  */
    /* JADX WARN: Code duplicated, block: B:309:0x0863  */
    /* JADX WARN: Code duplicated, block: B:310:0x0868  */
    /* JADX WARN: Code duplicated, block: B:312:0x086e  */
    /* JADX WARN: Code duplicated, block: B:315:0x089d  */
    /* JADX WARN: Code duplicated, block: B:318:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:319:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:321:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:331:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:334:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:337:0x090e  */
    /* JADX WARN: Code duplicated, block: B:338:0x0913  */
    /* JADX WARN: Code duplicated, block: B:341:0x092b  */
    /* JADX WARN: Code duplicated, block: B:344:0x093b  */
    /* JADX WARN: Code duplicated, block: B:346:0x0955  */
    /* JADX WARN: Code duplicated, block: B:349:0x0966  */
    /* JADX WARN: Code duplicated, block: B:353:0x0986  */
    /* JADX WARN: Code duplicated, block: B:364:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:374:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:377:0x09e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:378:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:379:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:382:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:383:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:386:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:388:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:394:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:395:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:399:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:401:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:409:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:413:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:419:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:420:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a8f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:424:0x0a91  */
    /* JADX WARN: Code duplicated, block: B:425:0x0aa2  */
    /* JADX WARN: Code duplicated, block: B:432:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:435:0x0ac9  */
    /* JADX WARN: Code duplicated, block: B:436:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:438:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:441:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:442:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:445:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:446:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:449:0x0aff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:452:0x0b07  */
    /* JADX WARN: Code duplicated, block: B:455:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:464:0x0b3c  */
    /* JADX WARN: Code duplicated, block: B:467:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b60  */
    /* JADX WARN: Code duplicated, block: B:476:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:477:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:479:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:489:0x08d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:505:0x0619 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:? A[LOOP:1: B:204:0x0607->B:506:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x05f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0619 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:? A[LOOP:2: B:193:0x05e1->B:509:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x05c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x05bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x056b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x058c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:522:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:523:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:526:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0298  */
    /* JADX WARN: Code duplicated, block: B:550:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:555:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:559:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x029b  */
    /* JADX WARN: Code duplicated, block: B:560:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0314  */
    /* JADX WARN: Code duplicated, block: B:77:0x0319  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0330  */
    /* JADX WARN: Code duplicated, block: B:83:0x0334  */
    /* JADX WARN: Code duplicated, block: B:96:0x0367  */
    /* JADX WARN: Code duplicated, block: B:98:0x036e A[PHI: r0 r1 r8 r11 r15 r22 r23 r24 r25
  0x036e: PHI (r0v31 Vb1) = (r0v14 Vb1), (r0v14 Vb1), (r0v14 Vb1), (r0v14 Vb1), (r0v36 Vb1) binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r1v24 java.lang.String) = 
  (r1v15 java.lang.String)
  (r1v15 java.lang.String)
  (r1v15 java.lang.String)
  (r1v15 java.lang.String)
  (r1v29 java.lang.String)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r8v6 tb1) = (r8v2 tb1), (r8v2 tb1), (r8v2 tb1), (r8v2 tb1), (r8v15 tb1) binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r11v7 java.lang.String) = 
  (r11v4 java.lang.String)
  (r11v4 java.lang.String)
  (r11v4 java.lang.String)
  (r11v4 java.lang.String)
  (r11v12 java.lang.String)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r15v7 java.lang.Boolean) = 
  (r15v4 java.lang.Boolean)
  (r15v4 java.lang.Boolean)
  (r15v4 java.lang.Boolean)
  (r15v4 java.lang.Boolean)
  (r15v11 java.lang.Boolean)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r22v5 java.lang.Object) = 
  (r22v2 java.lang.Object)
  (r22v2 java.lang.Object)
  (r22v2 java.lang.Object)
  (r22v2 java.lang.Object)
  (r22v10 java.lang.Object)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r23v5 java.lang.Object) = 
  (r23v2 java.lang.Object)
  (r23v2 java.lang.Object)
  (r23v2 java.lang.Object)
  (r23v2 java.lang.Object)
  (r23v7 java.lang.Object)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r24v7 java.lang.String) = 
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v9 java.lang.String)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r25v2 java.lang.String) = 
  (r25v1 java.lang.String)
  (r25v1 java.lang.String)
  (r25v1 java.lang.String)
  (r25v1 java.lang.String)
  (r25v6 java.lang.String)
 binds: [B:84:0x0335, B:87:0x033a, B:88:0x033c, B:90:0x0348, B:95:0x0365] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v256 */
    /* JADX WARN: Type inference failed for: r0v257 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45, types: [Vb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r1v26, types: [Vb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v30, types: [Vb1] */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r25v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18, types: [Vb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [Vb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v60, types: [Vb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63, types: [Vb1] */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v71, types: [Vb1] */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v24, types: [Vb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v38, types: [Vb1] */
    public static final Object f(C2191Vb1 c2191Vb1, String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1567Pb1 c1567Pb1;
        C7954tb1 c7954tb1B;
        Object obj;
        Object obj2;
        Boolean boolJ;
        String str3;
        String str4;
        String str5;
        Object objG;
        C7954tb1 c7954tb1;
        C0320Db1 c0320Db1;
        String str6;
        JSONObject jSONObjectR;
        G03 g03;
        String str7;
        C5811lb1 c5811lb1;
        Object objN;
        C0320Db1 c0320Db2;
        boolean zB;
        JSONObject jSONObjectR2;
        String str8;
        Boolean bool;
        int i2;
        String str9;
        ?? r1;
        C7954tb1 c7954tb2;
        Object obj3;
        Object obj4;
        String str10;
        String str11;
        C7954tb1 c7954tb3;
        int i3;
        ?? r0;
        ?? r25;
        Boolean bool2;
        String str12;
        Object objK;
        Object obj5;
        int i4;
        ?? r2;
        Object objG2;
        ?? r8;
        C7954tb1 c7954tb4;
        String str13;
        JSONObject jSONObject;
        C0320Db1 c0320Db3;
        int iC;
        String str14;
        String str15;
        C0320Db1 c0320Db4;
        String str16;
        C0320Db1 c0320Db5;
        ?? r4;
        String str17;
        List listM;
        int i5;
        Object obj6;
        ?? r5;
        String strP0;
        String str18;
        JSONObject jSONObjectR3;
        List list;
        AbstractC7686sb1 abstractC7686sb1K;
        String str19;
        String str20;
        String str21;
        Boolean bool3;
        XU xu;
        C6347nb1 c6347nb1H;
        String str22;
        AbstractC7686sb1 c7151qb1;
        String str23;
        C0320Db1 c0320Db6;
        String str24;
        String str25;
        JSONObject jSONObjectR4;
        String str26;
        JSONObject jSONObjectR5;
        String str27;
        C0320Db1 c0320Db7;
        C6347nb1 c6347nb1;
        boolean z;
        String str28;
        Boolean bool4;
        C0320Db1 c0320Db8;
        Object objK2;
        C7954tb1 c7954tb5;
        AbstractC7686sb1 abstractC7686sb1;
        String str29;
        String str30;
        String strD;
        int length;
        C0112Bb1 c0112Bb1;
        C0112Bb1 c0112Bb2;
        Set setT0;
        boolean z2;
        Iterator it;
        Iterator it2;
        Object c9562zb1;
        Iterator it3;
        Iterator it4;
        C0008Ab1 c0008Ab1M;
        Iterator it5;
        List list2;
        Iterator it6;
        boolean z3;
        C0008Ab1 c0008Ab1M2;
        boolean z4;
        boolean zB2;
        List list3;
        String str31;
        String str32;
        Object obj7;
        String str33;
        boolean zEquals;
        Context context;
        Object obj8;
        ?? r22;
        boolean z5;
        GB2 gb2;
        JSONObject jSONObjectR6;
        Object nu1;
        Boolean bool5;
        boolean z6;
        Object obj9;
        JSONObject jSONObjectR7;
        JSONObject jSONObjectR8;
        ?? r6;
        C7151qb1 c7151qb2;
        List list4;
        Object obj10;
        ?? r7;
        JSONObject jSONObject2;
        ?? r9;
        String str34;
        C0320Db1 c0320Db9;
        Object nu2;
        C7954tb1 c7954tb6;
        C0320Db1 c0320Db10;
        C0320Db1 c0320Db11;
        C7954tb1 c7954tb7;
        Object objG3;
        Object nu3;
        ?? r10;
        Object obj11;
        C0320Db1 c0320Db12;
        boolean z7;
        int i6;
        String str35;
        boolean z8;
        String str36;
        String str37;
        String strE;
        String strA;
        String strH;
        Object nu4;
        Boolean bool6;
        boolean z9;
        Object obj12;
        String str38;
        int iC2;
        String str39;
        String str40;
        JSONObject jSONObjectR9;
        String str41;
        C2191Vb1 c2191Vb2 = c2191Vb1;
        c2191Vb1.getClass();
        if (interfaceC4174fU instanceof C1567Pb1) {
            c1567Pb1 = (C1567Pb1) interfaceC4174fU;
            int i7 = c1567Pb1.b0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1567Pb1.b0 = i7 - Integer.MIN_VALUE;
            } else {
                c1567Pb1 = new C1567Pb1(c2191Vb2, interfaceC4174fU);
            }
        } else {
            c1567Pb1 = new C1567Pb1(c2191Vb2, interfaceC4174fU);
        }
        Object objG4 = c1567Pb1.Z;
        XU xu2 = XU.O;
        String str42 = "nothing_to_do";
        String str43 = "voice";
        Object obj13 = "assistant_name";
        String str44 = "needs_input";
        String str45 = "";
        switch (c1567Pb1.b0) {
            case 0:
                Gg3.i(objG4);
                if (str.length() == 0) {
                    JSONObject jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Kaunsi setting badalni hai? Ye badal sakti hoon: ", AbstractC6552oM.Q(AbstractC0216Cb1.e(), ", ", null, null, C9557za1.d0, 30), "."), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR10;
                    }
                    jSONObjectR10.put("_reason", "needs_input");
                    return jSONObjectR10;
                }
                c7954tb1B = AbstractC0216Cb1.b(str);
                if (c7954tb1B == null) {
                    JSONObject jSONObjectQ = q(str);
                    if (jSONObjectQ == null) {
                        jSONObjectQ = r(str);
                    }
                    return jSONObjectQ;
                }
                boolean zA = AbstractC0216Cb1.a(c7954tb1B);
                obj = "voice_engine";
                int i8 = c7954tb1B.d;
                obj2 = "on";
                boolJ = i8 == 1 ? AbstractC0216Cb1.j(str2) : null;
                if (zA && i8 == 1 && boolJ == null) {
                    c1567Pb1.R = c7954tb1B;
                    c1567Pb1.b0 = 1;
                    objG4 = c2191Vb2.g(c7954tb1B, c1567Pb1);
                    if (objG4 == xu2) {
                        return xu2;
                    }
                    c7954tb1 = c7954tb1B;
                    c0320Db1 = (C0320Db1) objG4;
                    if (c0320Db1 != null) {
                        str6 = c0320Db1.b;
                    } else {
                        str6 = null;
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", NK.g(c7954tb1.b, " on karun ya off?", str6 != null ? AbstractC6079mb1.e(" (abhi ", str6, " hai)") : ""), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "needs_input");
                    return jSONObjectR;
                }
                if (zA && i8 == 1) {
                    c1567Pb1.R = c2191Vb2;
                    str5 = str;
                    c1567Pb1.S = str5;
                    str4 = str2;
                    c1567Pb1.T = str4;
                    c1567Pb1.U = c7954tb1B;
                    c1567Pb1.V = boolJ;
                    c1567Pb1.b0 = 2;
                    objG = c2191Vb2.g(c7954tb1B, c1567Pb1);
                    if (objG == xu2) {
                        return xu2;
                    }
                    c0320Db2 = (C0320Db1) objG;
                    if (c0320Db2 != null) {
                        zB = AbstractC2894ag3.b(boolJ, Boolean.TRUE);
                        c2191Vb2.getClass();
                        if (AbstractC2894ag3.b(c0320Db2.a, l(zB))) {
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb1B.b, " pehle se hi "), c0320Db2.b, " hai — kuch nahi badla."), true);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR2;
                            }
                            jSONObjectR2.put("_reason", "nothing_to_do");
                            return jSONObjectR2;
                        }
                    }
                    str3 = str5;
                    c2191Vb2 = c2191Vb2;
                } else {
                    str3 = str;
                    str4 = str2;
                }
                List list5 = AbstractC0216Cb1.a;
                g03 = c7954tb1B.e;
                str7 = " hai — kuch nahi badla.";
                if (g03 instanceof C5811lb1) {
                    c5811lb1 = (C5811lb1) g03;
                } else {
                    c5811lb1 = null;
                }
                if (c5811lb1 == null || !c5811lb1.c || boolJ == null || boolJ.equals(Boolean.valueOf(c5811lb1.b))) {
                    str8 = str4;
                    bool = boolJ;
                    i2 = 0;
                } else {
                    c1567Pb1.R = c2191Vb2;
                    c1567Pb1.S = str3;
                    c1567Pb1.T = str4;
                    c1567Pb1.U = c7954tb1B;
                    c1567Pb1.V = boolJ;
                    c1567Pb1.b0 = 3;
                    objN = c2191Vb2.n(c1567Pb1);
                    if (objN == xu2) {
                        return xu2;
                    }
                    if (((Boolean) objN).booleanValue()) {
                        str8 = str4;
                        bool = boolJ;
                        i2 = 1;
                    } else {
                        str8 = str4;
                        bool = boolJ;
                        i2 = 0;
                    }
                }
                str9 = str3;
                r1 = c2191Vb2;
                c7954tb2 = c7954tb1B;
                if (c7954tb2.e instanceof C4741hb1) {
                    str42 = "nothing_to_do";
                    str44 = "needs_input";
                    obj13 = obj13;
                    obj3 = obj;
                    obj4 = obj2;
                    str10 = str7;
                    int i9 = i2;
                    str11 = str9;
                    c7954tb3 = c7954tb2;
                    i3 = i9;
                    r0 = r1;
                } else {
                    c1567Pb1.R = r1;
                    c1567Pb1.S = str9;
                    c1567Pb1.T = str8;
                    c1567Pb1.U = c7954tb2;
                    c1567Pb1.V = bool;
                    c1567Pb1.X = i2;
                    c1567Pb1.b0 = 4;
                    str10 = str7;
                    r25 = i2;
                    obj3 = obj;
                    bool2 = bool;
                    str12 = str8;
                    obj4 = obj2;
                    objK = r1.k(c7954tb2, bool, r25, null, c1567Pb1);
                    if (objK == xu2) {
                        return xu2;
                    }
                    c7954tb3 = c7954tb2;
                    obj5 = objK;
                    bool = bool2;
                    i4 = r25 == true ? 1 : 0;
                    r2 = r1;
                    str11 = str9;
                    jSONObject = (JSONObject) obj5;
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                    str8 = str12;
                    i3 = i4;
                    r0 = r2;
                }
                c1567Pb1.R = r0;
                c1567Pb1.S = str11;
                c1567Pb1.T = str8;
                c1567Pb1.U = c7954tb3;
                c1567Pb1.V = bool;
                c1567Pb1.X = i3 == true ? 1 : 0;
                c1567Pb1.b0 = 5;
                objG2 = r0.g(c7954tb3, c1567Pb1);
                if (objG2 == xu2) {
                    return xu2;
                }
                String str46 = str11;
                r8 = r0;
                c7954tb4 = c7954tb3;
                str13 = str46;
                c0320Db3 = (C0320Db1) objG2;
                if (c0320Db3 == null) {
                    r8.getClass();
                    return r(str13);
                }
                iC = AbstractC0094Ax.C(c7954tb4.d);
                if (iC != 0) {
                    str14 = " pehle se hi ";
                    if (iC == 1) {
                        str17 = str44;
                        c1567Pb1.R = r8;
                        c1567Pb1.S = str8;
                        c1567Pb1.T = c7954tb4;
                        c1567Pb1.U = bool;
                        c1567Pb1.V = c0320Db3;
                        c1567Pb1.X = i3;
                        c1567Pb1.b0 = 6;
                        listM = r8.m(c7954tb4);
                        if (listM == xu2) {
                            return xu2;
                        }
                        i5 = i3;
                        ?? r33 = r8;
                        obj6 = listM;
                        r5 = r33;
                        list = (List) obj6;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                            str45 = "";
                            zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                            list3 = AbstractC0216Cb1.k;
                            if (zB2) {
                                abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                            } else {
                                abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                            }
                        } else {
                            str45 = "";
                            abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                        }
                        str19 = c7954tb4.a;
                        str20 = str43;
                        if (AbstractC2894ag3.b(str19, str20)) {
                            str21 = str20;
                            if (!(abstractC7686sb1K instanceof C7151qb1)) {
                                Map map = AbstractC6392nk2.a;
                                if (str8 == null) {
                                    str30 = str45;
                                } else {
                                    str30 = str8;
                                }
                                strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                                length = strD.length();
                                abstractC7686sb1K = abstractC7686sb1K;
                                c0112Bb1 = C0112Bb1.b;
                                obj13 = obj13;
                                c0112Bb2 = C0112Bb1.c;
                                if (length == 0) {
                                    str19 = str19;
                                    c9562zb1 = c0112Bb1;
                                    c1567Pb1 = c1567Pb1;
                                    bool3 = bool;
                                    xu = xu2;
                                } else {
                                    str19 = str19;
                                    xu = xu2;
                                    bool3 = bool;
                                    setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                                    z2 = setT0 instanceof Collection;
                                    if (z2 || !setT0.isEmpty()) {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2 || !setT0.isEmpty()) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else if (z2 || !setT0.isEmpty()) {
                                                                it5 = setT0.iterator();
                                                                while (true) {
                                                                    if (!it5.hasNext()) {
                                                                        list2 = AbstractC0216Cb1.o;
                                                                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                                                            it6 = list2.iterator();
                                                                            while (true) {
                                                                                if (it6.hasNext()) {
                                                                                    if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        c9562zb1 = c0112Bb2;
                                                                    } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                    }
                                                                    c9562zb1 = c0112Bb1;
                                                                }
                                                            } else {
                                                                list2 = AbstractC0216Cb1.o;
                                                                if (list2 instanceof Collection) {
                                                                    it6 = list2.iterator();
                                                                    while (true) {
                                                                        if (it6.hasNext()) {
                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                c9562zb1 = c0112Bb1;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    it6 = list2.iterator();
                                                                    while (true) {
                                                                        if (it6.hasNext()) {
                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                c9562zb1 = c0112Bb1;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb2;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c1567Pb1 = c1567Pb1;
                                        if (z2) {
                                            it3 = setT0.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    it4 = it3;
                                                    if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                        c9562zb1 = new C9562zb1(true);
                                                    } else {
                                                        it3 = it4;
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = setT0.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    it4 = it3;
                                                    if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                        c9562zb1 = new C9562zb1(true);
                                                    } else {
                                                        it3 = it4;
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                List list6 = AbstractC4640hC1.a;
                                boolean zB3 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                                z3 = c9562zb1 instanceof C9562zb1;
                                if (!z3 && (z4 = ((C9562zb1) c9562zb1).b) != zB3) {
                                    UB1 ub1A = AbstractC4640hC1.a((EnumC4104fC1) r5.b.a());
                                    List list7 = AbstractC4640hC1.a;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj14 : list7) {
                                        List list8 = AbstractC4640hC1.a;
                                        if (AbstractC4640hC1.b(((UB1) obj14).a) == z4) {
                                            arrayList.add(obj14);
                                        }
                                    }
                                    String strQ = AbstractC6552oM.Q(arrayList, " ya ", null, null, C9557za1.c0, 30);
                                    String str47 = z4 ? "ladki" : "ladke";
                                    String str48 = z4 ? "ladke" : "ladki";
                                    StringBuilder sb = new StringBuilder();
                                    String str49 = ub1A.b;
                                    AbstractC0707Gu0.p(sb, str49, " ki awaaz ", str48, " ki hi rehti hai ('kar rahi hoon' / 'kar raha hoon' isi se chalta hai), isliye ");
                                    AbstractC0707Gu0.p(sb, str47, " ki awaaz is setting se nahi lagti. Kuch nahi badla. ", str47, " ki awaaz ke liye persona badalta hai: ");
                                    JSONObject jSONObjectR11 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(sb, strQ, ". User ko yahi batao aur poochho kise bulana hai; wo naam le tab switch_persona. (", str49, " ki hi koi doosri awaaz chahiye to value='next'.)"), false);
                                    if (AbstractC8011tn2.o(str17)) {
                                        return jSONObjectR11;
                                    }
                                    jSONObjectR11.put("_reason", str17);
                                    return jSONObjectR11;
                                }
                                if (c9562zb1 instanceof C0008Ab1) {
                                    List list9 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                                    if (c6347nb1H == null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (z3) {
                                    c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                                    if (c0008Ab1M2 != null || (c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, c0008Ab1M2.b)) == null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (c9562zb1.equals(c0112Bb1)) {
                                    List list10 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                } else {
                                    if (!c9562zb1.equals(c0112Bb2)) {
                                        throw new C6288nN();
                                    }
                                    c6347nb1H = null;
                                }
                            }
                            if (c6347nb1H != null) {
                                if (str8 == null) {
                                    str22 = str45;
                                } else {
                                    str22 = str8;
                                }
                                if (AbstractC8011tn2.o(str22)) {
                                    str22 = "next";
                                }
                            } else {
                                str22 = null;
                            }
                            if (c6347nb1H != null) {
                                c7151qb1 = new C7151qb1(c6347nb1H);
                            } else {
                                c7151qb1 = abstractC7686sb1K;
                            }
                            if (c7151qb1 instanceof C7151qb1) {
                                str23 = str17;
                                c0320Db6 = c0320Db3;
                                str24 = str21;
                                if (c7151qb1 instanceof C7418rb1) {
                                    if (str8 == null) {
                                        str26 = str45;
                                    } else {
                                        str26 = str8;
                                    }
                                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                    if (AbstractC8011tn2.o("ambiguous")) {
                                        return jSONObjectR5;
                                    }
                                    jSONObjectR5.put("_reason", "ambiguous");
                                    return jSONObjectR5;
                                }
                                if (c7151qb1.equals(C6883pb1.a)) {
                                    throw new C6288nN();
                                }
                                if (str8 == null) {
                                    str8 = str45;
                                }
                                String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                String str50 = c0320Db6.b;
                                if (AbstractC2894ag3.b(str19, str24)) {
                                    str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                } else {
                                    str25 = str45;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                AbstractC0707Gu0.p(sb2, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                AbstractC0707Gu0.p(sb2, strQ2, ". (Abhi: ", str50, ")");
                                sb2.append(str25);
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb2.toString(), false);
                                if (AbstractC8011tn2.o(str23)) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", str23);
                                return jSONObjectR4;
                            }
                            if (c7954tb4.e instanceof C4741hb1) {
                                c6347nb1 = ((C7151qb1) c7151qb1).a;
                                if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                    c1567Pb1 = c1567Pb1;
                                    if (i5 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1567Pb1.R = r5;
                                    c1567Pb1.S = c7954tb4;
                                    Boolean bool7 = bool3;
                                    c1567Pb1.T = bool7;
                                    c1567Pb1.U = c0320Db3;
                                    c1567Pb1.V = str22;
                                    c1567Pb1.W = c7151qb1;
                                    c1567Pb1.b0 = 7;
                                    String str51 = c6347nb1.a;
                                    str15 = str17;
                                    str28 = str22;
                                    str43 = str21;
                                    bool4 = bool7;
                                    c0320Db8 = c0320Db3;
                                    objK2 = r5.k(c7954tb4, null, z, str51, c1567Pb1);
                                    xu2 = xu;
                                    if (objK2 != xu2) {
                                        c7954tb5 = c7954tb4;
                                        abstractC7686sb1 = c7151qb1;
                                        str29 = str28;
                                        r7 = r5;
                                        jSONObject2 = (JSONObject) objK2;
                                        if (jSONObject2 != null) {
                                            return jSONObject2;
                                        }
                                        c0320Db7 = c0320Db8;
                                        bool = bool4;
                                        String str52 = str29;
                                        c7151qb1 = abstractC7686sb1;
                                        c7954tb4 = c7954tb5;
                                        str27 = str52;
                                        r6 = r7;
                                        c7151qb2 = (C7151qb1) c7151qb1;
                                        C6347nb1 c6347nb2 = c7151qb2.a;
                                        String str53 = c6347nb2.a;
                                        list4 = c6347nb2.b;
                                        if (1 <= AbstractC6820pM.f(list4)) {
                                            obj10 = list4.get(1);
                                        } else {
                                            obj10 = c7151qb2.a.a;
                                        }
                                        c0320Db5 = new C0320Db1(str53, (String) obj10);
                                        c0320Db3 = c0320Db7;
                                        str16 = str27;
                                        c7954tb4 = c7954tb4;
                                        r4 = r6;
                                    }
                                }
                                return xu2;
                            }
                            str27 = str22;
                            str15 = str17;
                            str43 = str21;
                            xu2 = xu;
                            c1567Pb1 = c1567Pb1;
                            c0320Db7 = c0320Db3;
                            bool = bool3;
                            r6 = r5;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb3 = c7151qb2.a;
                            String str54 = c6347nb3.a;
                            list4 = c6347nb3.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str54, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                        } else {
                            str21 = str20;
                        }
                        bool3 = bool;
                        xu = xu2;
                        obj13 = obj13;
                        c6347nb1H = null;
                        if (c6347nb1H != null) {
                            if (str8 == null) {
                                str22 = str45;
                            } else {
                                str22 = str8;
                            }
                            if (AbstractC8011tn2.o(str22)) {
                                str22 = "next";
                            }
                        } else {
                            str22 = null;
                        }
                        if (c6347nb1H != null) {
                            c7151qb1 = new C7151qb1(c6347nb1H);
                        } else {
                            c7151qb1 = abstractC7686sb1K;
                        }
                        if (c7151qb1 instanceof C7151qb1) {
                            str23 = str17;
                            c0320Db6 = c0320Db3;
                            str24 = str21;
                            if (c7151qb1 instanceof C7418rb1) {
                                if (str8 == null) {
                                    str26 = str45;
                                } else {
                                    str26 = str8;
                                }
                                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                if (AbstractC8011tn2.o("ambiguous")) {
                                    return jSONObjectR5;
                                }
                                jSONObjectR5.put("_reason", "ambiguous");
                                return jSONObjectR5;
                            }
                            if (c7151qb1.equals(C6883pb1.a)) {
                                throw new C6288nN();
                            }
                            if (str8 == null) {
                                str8 = str45;
                            }
                            String strQ3 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                            String str55 = c0320Db6.b;
                            if (AbstractC2894ag3.b(str19, str24)) {
                                str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                            } else {
                                str25 = str45;
                            }
                            StringBuilder sb3 = new StringBuilder();
                            AbstractC0707Gu0.p(sb3, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                            AbstractC0707Gu0.p(sb3, strQ3, ". (Abhi: ", str55, ")");
                            sb3.append(str25);
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb3.toString(), false);
                            if (AbstractC8011tn2.o(str23)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", str23);
                            return jSONObjectR4;
                        }
                        if (c7954tb4.e instanceof C4741hb1) {
                            c6347nb1 = ((C7151qb1) c7151qb1).a;
                            if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                c1567Pb1 = c1567Pb1;
                                if (i5 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1567Pb1.R = r5;
                                c1567Pb1.S = c7954tb4;
                                Boolean bool8 = bool3;
                                c1567Pb1.T = bool8;
                                c1567Pb1.U = c0320Db3;
                                c1567Pb1.V = str22;
                                c1567Pb1.W = c7151qb1;
                                c1567Pb1.b0 = 7;
                                String str56 = c6347nb1.a;
                                str15 = str17;
                                str28 = str22;
                                str43 = str21;
                                bool4 = bool8;
                                c0320Db8 = c0320Db3;
                                objK2 = r5.k(c7954tb4, null, z, str56, c1567Pb1);
                                xu2 = xu;
                                if (objK2 != xu2) {
                                    c7954tb5 = c7954tb4;
                                    abstractC7686sb1 = c7151qb1;
                                    str29 = str28;
                                    r7 = r5;
                                    jSONObject2 = (JSONObject) objK2;
                                    if (jSONObject2 != null) {
                                        return jSONObject2;
                                    }
                                    c0320Db7 = c0320Db8;
                                    bool = bool4;
                                    String str57 = str29;
                                    c7151qb1 = abstractC7686sb1;
                                    c7954tb4 = c7954tb5;
                                    str27 = str57;
                                    r6 = r7;
                                    c7151qb2 = (C7151qb1) c7151qb1;
                                    C6347nb1 c6347nb4 = c7151qb2.a;
                                    String str58 = c6347nb4.a;
                                    list4 = c6347nb4.b;
                                    if (1 <= AbstractC6820pM.f(list4)) {
                                        obj10 = list4.get(1);
                                    } else {
                                        obj10 = c7151qb2.a.a;
                                    }
                                    c0320Db5 = new C0320Db1(str58, (String) obj10);
                                    c0320Db3 = c0320Db7;
                                    str16 = str27;
                                    c7954tb4 = c7954tb4;
                                    r4 = r6;
                                }
                            }
                            return xu2;
                        }
                        str27 = str22;
                        str15 = str17;
                        str43 = str21;
                        xu2 = xu;
                        c1567Pb1 = c1567Pb1;
                        c0320Db7 = c0320Db3;
                        bool = bool3;
                        r6 = r5;
                        c7151qb2 = (C7151qb1) c7151qb1;
                        C6347nb1 c6347nb5 = c7151qb2.a;
                        String str59 = c6347nb5.a;
                        list4 = c6347nb5.b;
                        if (1 <= AbstractC6820pM.f(list4)) {
                            obj10 = list4.get(1);
                        } else {
                            obj10 = c7151qb2.a.a;
                        }
                        c0320Db5 = new C0320Db1(str59, (String) obj10);
                        c0320Db3 = c0320Db7;
                        str16 = str27;
                        c7954tb4 = c7954tb4;
                        r4 = r6;
                    } else {
                        if (iC == 2) {
                            throw new C6288nN();
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        strP0 = AbstractC5868ln2.p0(30, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str8).toString(), '\"', '\'')).toString());
                        if (strP0.length() == 0) {
                            jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), c7954tb4.b, " kya rakhna hai?"), false);
                            if (AbstractC8011tn2.o(str44)) {
                                return jSONObjectR3;
                            }
                            jSONObjectR3.put("_reason", str44);
                            return jSONObjectR3;
                        }
                        str18 = str44;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj13) || !g.contains(AbstractC0216Cb1.d(strP0))) {
                            C0320Db1 c0320Db13 = new C0320Db1(strP0, strP0);
                            obj3 = obj3;
                            str45 = "";
                            r4 = r8;
                            c0320Db5 = c0320Db13;
                            c0320Db3 = c0320Db3;
                            obj13 = obj13;
                            str43 = str43;
                            str16 = null;
                            c7954tb4 = c7954tb4;
                            str15 = str18;
                            xu2 = xu2;
                            c1567Pb1 = c1567Pb1;
                        } else {
                            c0320Db4 = new C0320Db1("", "Maya (default)");
                            str16 = null;
                            str15 = str18;
                        }
                    }
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            try {
                                C9238yN2 c9238yN2 = C9238yN2.a;
                                nu1 = Boolean.valueOf(C9238yN2.y());
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list11 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    try {
                        c1567Pb1.R = r4;
                        c1567Pb1.S = c7954tb4;
                        c1567Pb1.T = c0320Db3;
                        c1567Pb1.U = str16;
                        c1567Pb1.V = c0320Db5;
                        c1567Pb1.W = null;
                        c1567Pb1.Y = zEquals;
                        c1567Pb1.b0 = 8;
                        if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                            r22 = r4;
                            z5 = zEquals;
                            try {
                                c7954tb6 = c7954tb4;
                                r9 = r22;
                                c0320Db10 = c0320Db3;
                                str34 = str16;
                                c0320Db9 = c0320Db5;
                                nu2 = UG2.a;
                            } catch (Throwable th2) {
                                th = th2;
                                r9 = r22;
                                C0320Db1 c0320Db14 = c0320Db3;
                                str34 = str16;
                                c0320Db9 = c0320Db5;
                                nu2 = new NU1(th);
                                c7954tb6 = c7954tb4;
                                c0320Db10 = c0320Db14;
                            }
                            try {
                                c1567Pb1.R = r9;
                                c1567Pb1.S = c7954tb6;
                                c1567Pb1.T = c0320Db10;
                                c1567Pb1.U = str34;
                                c1567Pb1.V = c0320Db9;
                                c1567Pb1.W = nu2;
                                c1567Pb1.Y = z5;
                                c1567Pb1.b0 = 9;
                                objG3 = r9.g(c7954tb6, c1567Pb1);
                                if (objG3 != xu2) {
                                    c0320Db11 = c0320Db9;
                                    c7954tb7 = c7954tb6;
                                    objG4 = objG3;
                                    r9 = r9;
                                    try {
                                        nu3 = (C0320Db1) objG4;
                                        r10 = r9;
                                        break;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        nu3 = new NU1(th);
                                        r10 = r9;
                                    }
                                    obj11 = nu3;
                                    if (obj11 instanceof NU1) {
                                        obj11 = null;
                                    }
                                    c0320Db12 = (C0320Db1) obj11;
                                    if (!(nu2 instanceof NU1)) {
                                        if (c0320Db12 != null) {
                                            str41 = c0320Db12.a;
                                        } else {
                                            str41 = null;
                                        }
                                        if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                    } else {
                                        z7 = false;
                                    }
                                    File file = AbstractC3806e6.a;
                                    String str60 = c7954tb7.a;
                                    i6 = c7954tb7.f;
                                    if (i6 == 1) {
                                        str35 = "NOW";
                                    } else if (i6 == 2) {
                                        str35 = "NEXT_SESSION";
                                    } else {
                                        if (i6 != 3) {
                                            throw null;
                                        }
                                        str35 = "NEXT_BOOT";
                                    }
                                    String lowerCase = str35.toLowerCase(Locale.ROOT);
                                    z8 = z5;
                                    StringBuilder sb4 = new StringBuilder("SETTINGS set key=");
                                    sb4.append(str60);
                                    sb4.append(" ok=");
                                    sb4.append(z7);
                                    sb4.append(" applies=");
                                    AbstractC0094Ax.y(sb4, lowerCase);
                                    str36 = c7954tb7.b;
                                    if (!z7) {
                                        if (c0320Db12 != null || (str40 = c0320Db12.b) == null) {
                                            str40 = c0320Db10.b;
                                        }
                                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                        if (AbstractC8011tn2.o("error")) {
                                            return jSONObjectR9;
                                        }
                                        jSONObjectR9.put("_reason", "error");
                                        return jSONObjectR9;
                                    }
                                    str37 = c7954tb7.a;
                                    switch (str37.hashCode()) {
                                        case -2076339863:
                                            strE = (!str37.equals("battery_saver_wake_word") && !Ke3.b(r10.a).a) ? " (Ye tabhi kaam karta hai jab Battery saver on ho — abhi saver off hai.)" : str45;
                                            break;
                                        case -1613589672:
                                            if (str37.equals("language")) {
                                                Object obj15 = BG2.a;
                                                Context context2 = r10.a;
                                                C8128uE0 c8128uE0 = EnumC8942xG2.P;
                                                strA = BG2.a(context2);
                                                c8128uE0.getClass();
                                                if (C8128uE0.f(strA) == null) {
                                                    strE = " App ki screens bhi isi bhasha me ho gayi.";
                                                } else {
                                                    strE = str45;
                                                }
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        case -1186110119:
                                            strE = (!str37.equals("auto_update") && AbstractC2894ag3.b(c0320Db11.a, obj4)) ? " Abhi ek baar update check bhi kar rahi hoon." : str45;
                                            break;
                                        case -870907421:
                                            strE = (!str37.equals("battery_saver") && z8) ? " Voice Guardian ki awaaz-pehchan chalti rahe, isliye saver me 'Voice Guardian chalu rakho' bhi on kar diya. User ko ye bhi ek line me batao." : str45;
                                            break;
                                        case -209667601:
                                            if (str37.equals(obj3)) {
                                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        case -163871951:
                                            if (str37.equals("recording_mode")) {
                                                strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        case 112386354:
                                            if (str37.equals(str33)) {
                                                if (str34 != null) {
                                                    strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                                } else {
                                                    strH = str45;
                                                }
                                                try {
                                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                                } catch (Throwable th4) {
                                                    nu4 = new NU1(th4);
                                                }
                                                bool6 = Boolean.FALSE;
                                                z9 = nu4 instanceof NU1;
                                                obj12 = nu4;
                                                if (z9) {
                                                    obj12 = bool6;
                                                }
                                                if (((Boolean) obj12).booleanValue()) {
                                                    str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                                } else {
                                                    str38 = str45;
                                                }
                                                strE = AbstractC3708dj.j(strH, str38);
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        case 253745996:
                                            if (str37.equals(obj8)) {
                                                strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        case 757362655:
                                            if (str37.equals("conversation_mode")) {
                                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        case 1317356030:
                                            if (str37.equals(obj7)) {
                                                strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                            } else {
                                                strE = str45;
                                            }
                                            break;
                                        default:
                                            strE = str45;
                                            break;
                                    }
                                    String str61 = c0320Db10.b;
                                    String str62 = c0320Db12.b;
                                    List list12 = AbstractC0216Cb1.a;
                                    iC2 = AbstractC0094Ax.C(i6);
                                    if (iC2 == 0) {
                                        str39 = "Abhi se lagu.";
                                    } else if (iC2 == 1) {
                                        str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                                    } else {
                                        if (iC2 != 2) {
                                            throw new C6288nN();
                                        }
                                        str39 = "Ye phone agli baar restart hone pe kaam karega.";
                                    }
                                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61, " → "), str62, ". ", str39, strE), true);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                c0320Db11 = c0320Db9;
                                c7954tb7 = c7954tb6;
                                nu3 = new NU1(th);
                                r10 = r9;
                                obj11 = nu3;
                                if (obj11 instanceof NU1) {
                                    obj11 = null;
                                }
                                c0320Db12 = (C0320Db1) obj11;
                                if (!(nu2 instanceof NU1)) {
                                    z7 = false;
                                } else {
                                    if (c0320Db12 != null) {
                                        str41 = c0320Db12.a;
                                    } else {
                                        str41 = null;
                                    }
                                    if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                }
                                File file2 = AbstractC3806e6.a;
                                String str63 = c7954tb7.a;
                                i6 = c7954tb7.f;
                                if (i6 == 1) {
                                    str35 = "NOW";
                                } else if (i6 == 2) {
                                    str35 = "NEXT_SESSION";
                                } else {
                                    if (i6 != 3) {
                                        throw null;
                                    }
                                    str35 = "NEXT_BOOT";
                                }
                                String lowerCase2 = str35.toLowerCase(Locale.ROOT);
                                z8 = z5;
                                StringBuilder sb5 = new StringBuilder("SETTINGS set key=");
                                sb5.append(str63);
                                sb5.append(" ok=");
                                sb5.append(z7);
                                sb5.append(" applies=");
                                AbstractC0094Ax.y(sb5, lowerCase2);
                                str36 = c7954tb7.b;
                                if (!z7) {
                                    if (c0320Db12 != null) {
                                        str40 = c0320Db10.b;
                                    } else {
                                        str40 = c0320Db10.b;
                                    }
                                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                    if (AbstractC8011tn2.o("error")) {
                                        return jSONObjectR9;
                                    }
                                    jSONObjectR9.put("_reason", "error");
                                    return jSONObjectR9;
                                }
                                str37 = c7954tb7.a;
                                switch (str37.hashCode()) {
                                    case -2076339863:
                                        if (!str37.equals("battery_saver_wake_word")) {
                                        }
                                        break;
                                    case -1613589672:
                                        if (str37.equals("language")) {
                                            strE = str45;
                                        } else {
                                            Object obj16 = BG2.a;
                                            Context context3 = r10.a;
                                            C8128uE0 c8128uE1 = EnumC8942xG2.P;
                                            strA = BG2.a(context3);
                                            c8128uE1.getClass();
                                            if (C8128uE0.f(strA) == null) {
                                                strE = " App ki screens bhi isi bhasha me ho gayi.";
                                            } else {
                                                strE = str45;
                                            }
                                        }
                                        break;
                                    case -1186110119:
                                        if (!str37.equals("auto_update")) {
                                        }
                                        break;
                                    case -870907421:
                                        if (!str37.equals("battery_saver")) {
                                        }
                                        break;
                                    case -209667601:
                                        if (str37.equals(obj3)) {
                                            strE = str45;
                                        } else {
                                            strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                        }
                                        break;
                                    case -163871951:
                                        if (str37.equals("recording_mode")) {
                                            strE = str45;
                                        } else {
                                            strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                        }
                                        break;
                                    case 112386354:
                                        if (str37.equals(str33)) {
                                            strE = str45;
                                        } else {
                                            if (str34 != null) {
                                                strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                            } else {
                                                strH = str45;
                                            }
                                            nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                            bool6 = Boolean.FALSE;
                                            z9 = nu4 instanceof NU1;
                                            obj12 = nu4;
                                            if (z9) {
                                                obj12 = bool6;
                                            }
                                            if (((Boolean) obj12).booleanValue()) {
                                                str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                            } else {
                                                str38 = str45;
                                            }
                                            strE = AbstractC3708dj.j(strH, str38);
                                        }
                                        break;
                                    case 253745996:
                                        if (str37.equals(obj8)) {
                                            strE = str45;
                                        } else {
                                            strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                        }
                                        break;
                                    case 757362655:
                                        if (str37.equals("conversation_mode")) {
                                            strE = str45;
                                        } else {
                                            strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                        }
                                        break;
                                    case 1317356030:
                                        if (str37.equals(obj7)) {
                                            strE = str45;
                                        } else {
                                            strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                        }
                                        break;
                                    default:
                                        strE = str45;
                                        break;
                                }
                                String str64 = c0320Db10.b;
                                String str65 = c0320Db12.b;
                                List list13 = AbstractC0216Cb1.a;
                                iC2 = AbstractC0094Ax.C(i6);
                                if (iC2 == 0) {
                                    str39 = "Abhi se lagu.";
                                } else if (iC2 == 1) {
                                    str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                                } else {
                                    if (iC2 != 2) {
                                        throw new C6288nN();
                                    }
                                    str39 = "Ye phone agli baar restart hone pe kaam karega.";
                                }
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str64, " → "), str65, ". ", str39, strE), true);
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r22 = r4;
                        z5 = zEquals;
                        r9 = r22;
                        C0320Db1 c0320Db15 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = new NU1(th);
                        c7954tb6 = c7954tb4;
                        c0320Db10 = c0320Db15;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file3 = AbstractC3806e6.a;
                            String str66 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase3 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb6 = new StringBuilder("SETTINGS set key=");
                            sb6.append(str66);
                            sb6.append(" ok=");
                            sb6.append(z7);
                            sb6.append(" applies=");
                            AbstractC0094Ax.y(sb6, lowerCase3);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj17 = BG2.a;
                                        Context context4 = r10.a;
                                        C8128uE0 c8128uE2 = EnumC8942xG2.P;
                                        strA = BG2.a(context4);
                                        c8128uE2.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str67 = c0320Db10.b;
                            String str68 = c0320Db12.b;
                            List list14 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str67, " → "), str68, ". ", str39, strE), true);
                        }
                        return xu2;
                    }
                    return xu2;
                }
                str14 = " pehle se hi ";
                str15 = str44;
                boolean zB4 = AbstractC2894ag3.b(bool, Boolean.TRUE);
                r8.getClass();
                String strL = l(zB4);
                c0320Db4 = new C0320Db1(strL, strL);
                str16 = null;
                ?? r34 = r8;
                c0320Db5 = c0320Db4;
                r4 = r34;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN3 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list15 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set2 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file4 = AbstractC3806e6.a;
                        String str69 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase4 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb7 = new StringBuilder("SETTINGS set key=");
                        sb7.append(str69);
                        sb7.append(" ok=");
                        sb7.append(z7);
                        sb7.append(" applies=");
                        AbstractC0094Ax.y(sb7, lowerCase4);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj18 = BG2.a;
                                    Context context5 = r10.a;
                                    C8128uE0 c8128uE3 = EnumC8942xG2.P;
                                    strA = BG2.a(context5);
                                    c8128uE3.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str610 = c0320Db10.b;
                        String str611 = c0320Db12.b;
                        List list16 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str610, " → "), str611, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 1:
                c7954tb1 = (C7954tb1) c1567Pb1.R;
                Gg3.i(objG4);
                c0320Db1 = (C0320Db1) objG4;
                if (c0320Db1 != null) {
                    str6 = c0320Db1.b;
                } else {
                    str6 = null;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.g(c7954tb1.b, " on karun ya off?", str6 != null ? AbstractC6079mb1.e(" (abhi ", str6, " hai)") : ""), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            case 2:
                Boolean bool9 = (Boolean) c1567Pb1.V;
                c7954tb1B = (C7954tb1) c1567Pb1.U;
                String str70 = (String) c1567Pb1.T;
                String str71 = (String) c1567Pb1.S;
                c2191Vb2 = (C2191Vb1) c1567Pb1.R;
                Gg3.i(objG4);
                obj = "voice_engine";
                obj2 = "on";
                str43 = "voice";
                boolJ = bool9;
                str4 = str70;
                objG = objG4;
                str5 = str71;
                c0320Db2 = (C0320Db1) objG;
                if (c0320Db2 != null) {
                    zB = AbstractC2894ag3.b(boolJ, Boolean.TRUE);
                    c2191Vb2.getClass();
                    if (AbstractC2894ag3.b(c0320Db2.a, l(zB))) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb1B.b, " pehle se hi "), c0320Db2.b, " hai — kuch nahi badla."), true);
                        if (AbstractC8011tn2.o("nothing_to_do")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "nothing_to_do");
                        return jSONObjectR2;
                    }
                }
                str3 = str5;
                c2191Vb2 = c2191Vb2;
                List list17 = AbstractC0216Cb1.a;
                g03 = c7954tb1B.e;
                str7 = " hai — kuch nahi badla.";
                if (g03 instanceof C5811lb1) {
                    c5811lb1 = (C5811lb1) g03;
                } else {
                    c5811lb1 = null;
                }
                if (c5811lb1 == null) {
                    c1567Pb1.R = c2191Vb2;
                    c1567Pb1.S = str3;
                    c1567Pb1.T = str4;
                    c1567Pb1.U = c7954tb1B;
                    c1567Pb1.V = boolJ;
                    c1567Pb1.b0 = 3;
                    objN = c2191Vb2.n(c1567Pb1);
                    if (objN == xu2) {
                        return xu2;
                    }
                    if (((Boolean) objN).booleanValue()) {
                        str8 = str4;
                        bool = boolJ;
                        i2 = 1;
                    }
                    str9 = str3;
                    r1 = c2191Vb2;
                    c7954tb2 = c7954tb1B;
                    if (c7954tb2.e instanceof C4741hb1) {
                        c1567Pb1.R = r1;
                        c1567Pb1.S = str9;
                        c1567Pb1.T = str8;
                        c1567Pb1.U = c7954tb2;
                        c1567Pb1.V = bool;
                        c1567Pb1.X = i2;
                        c1567Pb1.b0 = 4;
                        str10 = str7;
                        r25 = i2;
                        obj3 = obj;
                        bool2 = bool;
                        str12 = str8;
                        obj4 = obj2;
                        objK = r1.k(c7954tb2, bool, r25, null, c1567Pb1);
                        if (objK == xu2) {
                            return xu2;
                        }
                        c7954tb3 = c7954tb2;
                        obj5 = objK;
                        bool = bool2;
                        i4 = r25 == true ? 1 : 0;
                        r2 = r1;
                        str11 = str9;
                        jSONObject = (JSONObject) obj5;
                        if (jSONObject != null) {
                            return jSONObject;
                        }
                        str8 = str12;
                        i3 = i4;
                        r0 = r2;
                    } else {
                        str42 = "nothing_to_do";
                        str44 = "needs_input";
                        obj13 = obj13;
                        obj3 = obj;
                        obj4 = obj2;
                        str10 = str7;
                        int i10 = i2;
                        str11 = str9;
                        c7954tb3 = c7954tb2;
                        i3 = i10;
                        r0 = r1;
                    }
                    c1567Pb1.R = r0;
                    c1567Pb1.S = str11;
                    c1567Pb1.T = str8;
                    c1567Pb1.U = c7954tb3;
                    c1567Pb1.V = bool;
                    c1567Pb1.X = i3 == true ? 1 : 0;
                    c1567Pb1.b0 = 5;
                    objG2 = r0.g(c7954tb3, c1567Pb1);
                    if (objG2 == xu2) {
                        return xu2;
                    }
                    String str410 = str11;
                    r8 = r0;
                    c7954tb4 = c7954tb3;
                    str13 = str410;
                    c0320Db3 = (C0320Db1) objG2;
                    if (c0320Db3 == null) {
                        r8.getClass();
                        return r(str13);
                    }
                    iC = AbstractC0094Ax.C(c7954tb4.d);
                    if (iC != 0) {
                        str14 = " pehle se hi ";
                        if (iC == 1) {
                            if (iC == 2) {
                                throw new C6288nN();
                            }
                            if (str8 == null) {
                                str8 = "";
                            }
                            strP0 = AbstractC5868ln2.p0(30, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str8).toString(), '\"', '\'')).toString());
                            if (strP0.length() == 0) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), c7954tb4.b, " kya rakhna hai?"), false);
                                if (AbstractC8011tn2.o(str44)) {
                                    return jSONObjectR3;
                                }
                                jSONObjectR3.put("_reason", str44);
                                return jSONObjectR3;
                            }
                            str18 = str44;
                            if (AbstractC2894ag3.b(c7954tb4.a, obj13)) {
                            }
                            C0320Db1 c0320Db16 = new C0320Db1(strP0, strP0);
                            obj3 = obj3;
                            str45 = "";
                            r4 = r8;
                            c0320Db5 = c0320Db16;
                            c0320Db3 = c0320Db3;
                            obj13 = obj13;
                            str43 = str43;
                            str16 = null;
                            c7954tb4 = c7954tb4;
                            str15 = str18;
                            xu2 = xu2;
                            c1567Pb1 = c1567Pb1;
                            break;
                        } else {
                            str17 = str44;
                            c1567Pb1.R = r8;
                            c1567Pb1.S = str8;
                            c1567Pb1.T = c7954tb4;
                            c1567Pb1.U = bool;
                            c1567Pb1.V = c0320Db3;
                            c1567Pb1.X = i3;
                            c1567Pb1.b0 = 6;
                            listM = r8.m(c7954tb4);
                            if (listM == xu2) {
                                return xu2;
                            }
                            i5 = i3;
                            ?? r35 = r8;
                            obj6 = listM;
                            r5 = r35;
                            list = (List) obj6;
                            if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                                str45 = "";
                                zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                                list3 = AbstractC0216Cb1.k;
                                if (zB2) {
                                    abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                                } else {
                                    abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                                }
                            } else {
                                str45 = "";
                                abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                            }
                            str19 = c7954tb4.a;
                            str20 = str43;
                            if (AbstractC2894ag3.b(str19, str20)) {
                                str21 = str20;
                                if (!(abstractC7686sb1K instanceof C7151qb1)) {
                                    Map map2 = AbstractC6392nk2.a;
                                    if (str8 == null) {
                                        str30 = str45;
                                    } else {
                                        str30 = str8;
                                    }
                                    strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                                    length = strD.length();
                                    abstractC7686sb1K = abstractC7686sb1K;
                                    c0112Bb1 = C0112Bb1.b;
                                    obj13 = obj13;
                                    c0112Bb2 = C0112Bb1.c;
                                    if (length == 0) {
                                        str19 = str19;
                                        c9562zb1 = c0112Bb1;
                                        c1567Pb1 = c1567Pb1;
                                        bool3 = bool;
                                        xu = xu2;
                                    } else {
                                        str19 = str19;
                                        xu = xu2;
                                        bool3 = bool;
                                        setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                                        z2 = setT0 instanceof Collection;
                                        if (z2) {
                                            it = setT0.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    it2 = it;
                                                    c1567Pb1 = c1567Pb1;
                                                    if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                        c9562zb1 = new C9562zb1(false);
                                                    } else {
                                                        c1567Pb1 = c1567Pb1;
                                                        it = it2;
                                                    }
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    if (z2) {
                                                        it3 = setT0.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                it4 = it3;
                                                                if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                    c9562zb1 = new C9562zb1(true);
                                                                } else {
                                                                    it3 = it4;
                                                                }
                                                            } else {
                                                                c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                                if (c0008Ab1M != null) {
                                                                    c9562zb1 = c0008Ab1M;
                                                                } else {
                                                                    if (z2) {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb1;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        it3 = setT0.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                it4 = it3;
                                                                if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                    c9562zb1 = new C9562zb1(true);
                                                                } else {
                                                                    it3 = it4;
                                                                }
                                                            } else {
                                                                c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                                if (c0008Ab1M != null) {
                                                                    c9562zb1 = c0008Ab1M;
                                                                } else {
                                                                    if (z2) {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            it = setT0.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    it2 = it;
                                                    c1567Pb1 = c1567Pb1;
                                                    if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                        c9562zb1 = new C9562zb1(false);
                                                    } else {
                                                        c1567Pb1 = c1567Pb1;
                                                        it = it2;
                                                    }
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    if (z2) {
                                                        it3 = setT0.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                it4 = it3;
                                                                if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                    c9562zb1 = new C9562zb1(true);
                                                                } else {
                                                                    it3 = it4;
                                                                }
                                                            } else {
                                                                c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                                if (c0008Ab1M != null) {
                                                                    c9562zb1 = c0008Ab1M;
                                                                } else {
                                                                    if (z2) {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb1;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        it3 = setT0.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                it4 = it3;
                                                                if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                    c9562zb1 = new C9562zb1(true);
                                                                } else {
                                                                    it3 = it4;
                                                                }
                                                            } else {
                                                                c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                                if (c0008Ab1M != null) {
                                                                    c9562zb1 = c0008Ab1M;
                                                                } else {
                                                                    if (z2) {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it5 = setT0.iterator();
                                                                        while (true) {
                                                                            if (!it5.hasNext()) {
                                                                                list2 = AbstractC0216Cb1.o;
                                                                                if (list2 instanceof Collection) {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it6 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it6.hasNext()) {
                                                                                            if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c9562zb1 = c0112Bb2;
                                                                            } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    List list18 = AbstractC4640hC1.a;
                                    boolean zB5 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                                    z3 = c9562zb1 instanceof C9562zb1;
                                    if (!z3) {
                                    }
                                    if (c9562zb1 instanceof C0008Ab1) {
                                        List list19 = AbstractC0216Cb1.a;
                                        c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                                        if (c6347nb1H == null) {
                                            c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                        }
                                    } else if (z3) {
                                        c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                                        if (c0008Ab1M2 != null) {
                                            c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                        } else {
                                            c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                        }
                                    } else if (c9562zb1.equals(c0112Bb1)) {
                                        List list110 = AbstractC0216Cb1.a;
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    } else {
                                        if (!c9562zb1.equals(c0112Bb2)) {
                                            throw new C6288nN();
                                        }
                                        c6347nb1H = null;
                                    }
                                    break;
                                }
                                if (c6347nb1H != null) {
                                    if (str8 == null) {
                                        str22 = str45;
                                    } else {
                                        str22 = str8;
                                    }
                                    if (AbstractC8011tn2.o(str22)) {
                                        str22 = "next";
                                    }
                                } else {
                                    str22 = null;
                                }
                                if (c6347nb1H != null) {
                                    c7151qb1 = new C7151qb1(c6347nb1H);
                                } else {
                                    c7151qb1 = abstractC7686sb1K;
                                }
                                if (c7151qb1 instanceof C7151qb1) {
                                    str23 = str17;
                                    c0320Db6 = c0320Db3;
                                    str24 = str21;
                                    if (c7151qb1 instanceof C7418rb1) {
                                        if (str8 == null) {
                                            str26 = str45;
                                        } else {
                                            str26 = str8;
                                        }
                                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                        if (AbstractC8011tn2.o("ambiguous")) {
                                            return jSONObjectR5;
                                        }
                                        jSONObjectR5.put("_reason", "ambiguous");
                                        return jSONObjectR5;
                                    }
                                    if (c7151qb1.equals(C6883pb1.a)) {
                                        throw new C6288nN();
                                    }
                                    if (str8 == null) {
                                        str8 = str45;
                                    }
                                    String strQ4 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                    String str510 = c0320Db6.b;
                                    if (AbstractC2894ag3.b(str19, str24)) {
                                        str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                    } else {
                                        str25 = str45;
                                    }
                                    StringBuilder sb8 = new StringBuilder();
                                    AbstractC0707Gu0.p(sb8, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                    AbstractC0707Gu0.p(sb8, strQ4, ". (Abhi: ", str510, ")");
                                    sb8.append(str25);
                                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb8.toString(), false);
                                    if (AbstractC8011tn2.o(str23)) {
                                        return jSONObjectR4;
                                    }
                                    jSONObjectR4.put("_reason", str23);
                                    return jSONObjectR4;
                                }
                                if (c7954tb4.e instanceof C4741hb1) {
                                    c6347nb1 = ((C7151qb1) c7151qb1).a;
                                    if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                        c1567Pb1 = c1567Pb1;
                                        if (i5 != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        c1567Pb1.R = r5;
                                        c1567Pb1.S = c7954tb4;
                                        Boolean bool10 = bool3;
                                        c1567Pb1.T = bool10;
                                        c1567Pb1.U = c0320Db3;
                                        c1567Pb1.V = str22;
                                        c1567Pb1.W = c7151qb1;
                                        c1567Pb1.b0 = 7;
                                        String str511 = c6347nb1.a;
                                        str15 = str17;
                                        str28 = str22;
                                        str43 = str21;
                                        bool4 = bool10;
                                        c0320Db8 = c0320Db3;
                                        objK2 = r5.k(c7954tb4, null, z, str511, c1567Pb1);
                                        xu2 = xu;
                                        if (objK2 != xu2) {
                                            c7954tb5 = c7954tb4;
                                            abstractC7686sb1 = c7151qb1;
                                            str29 = str28;
                                            r7 = r5;
                                            jSONObject2 = (JSONObject) objK2;
                                            if (jSONObject2 != null) {
                                                return jSONObject2;
                                            }
                                            c0320Db7 = c0320Db8;
                                            bool = bool4;
                                            String str512 = str29;
                                            c7151qb1 = abstractC7686sb1;
                                            c7954tb4 = c7954tb5;
                                            str27 = str512;
                                            r6 = r7;
                                            c7151qb2 = (C7151qb1) c7151qb1;
                                            C6347nb1 c6347nb6 = c7151qb2.a;
                                            String str513 = c6347nb6.a;
                                            list4 = c6347nb6.b;
                                            if (1 <= AbstractC6820pM.f(list4)) {
                                                obj10 = list4.get(1);
                                            } else {
                                                obj10 = c7151qb2.a.a;
                                            }
                                            c0320Db5 = new C0320Db1(str513, (String) obj10);
                                            c0320Db3 = c0320Db7;
                                            str16 = str27;
                                            c7954tb4 = c7954tb4;
                                            r4 = r6;
                                        }
                                    }
                                    return xu2;
                                }
                                str27 = str22;
                                str15 = str17;
                                str43 = str21;
                                xu2 = xu;
                                c1567Pb1 = c1567Pb1;
                                c0320Db7 = c0320Db3;
                                bool = bool3;
                                r6 = r5;
                                c7151qb2 = (C7151qb1) c7151qb1;
                                C6347nb1 c6347nb7 = c7151qb2.a;
                                String str514 = c6347nb7.a;
                                list4 = c6347nb7.b;
                                if (1 <= AbstractC6820pM.f(list4)) {
                                    obj10 = list4.get(1);
                                } else {
                                    obj10 = c7151qb2.a.a;
                                }
                                c0320Db5 = new C0320Db1(str514, (String) obj10);
                                c0320Db3 = c0320Db7;
                                str16 = str27;
                                c7954tb4 = c7954tb4;
                                r4 = r6;
                            } else {
                                str21 = str20;
                            }
                            bool3 = bool;
                            xu = xu2;
                            obj13 = obj13;
                            c6347nb1H = null;
                            if (c6347nb1H != null) {
                                if (str8 == null) {
                                    str22 = str45;
                                } else {
                                    str22 = str8;
                                }
                                if (AbstractC8011tn2.o(str22)) {
                                    str22 = "next";
                                }
                            } else {
                                str22 = null;
                            }
                            if (c6347nb1H != null) {
                                c7151qb1 = new C7151qb1(c6347nb1H);
                            } else {
                                c7151qb1 = abstractC7686sb1K;
                            }
                            if (c7151qb1 instanceof C7151qb1) {
                                str23 = str17;
                                c0320Db6 = c0320Db3;
                                str24 = str21;
                                if (c7151qb1 instanceof C7418rb1) {
                                    if (str8 == null) {
                                        str26 = str45;
                                    } else {
                                        str26 = str8;
                                    }
                                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                    if (AbstractC8011tn2.o("ambiguous")) {
                                        return jSONObjectR5;
                                    }
                                    jSONObjectR5.put("_reason", "ambiguous");
                                    return jSONObjectR5;
                                }
                                if (c7151qb1.equals(C6883pb1.a)) {
                                    throw new C6288nN();
                                }
                                if (str8 == null) {
                                    str8 = str45;
                                }
                                String strQ5 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                String str515 = c0320Db6.b;
                                if (AbstractC2894ag3.b(str19, str24)) {
                                    str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                } else {
                                    str25 = str45;
                                }
                                StringBuilder sb9 = new StringBuilder();
                                AbstractC0707Gu0.p(sb9, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                AbstractC0707Gu0.p(sb9, strQ5, ". (Abhi: ", str515, ")");
                                sb9.append(str25);
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb9.toString(), false);
                                if (AbstractC8011tn2.o(str23)) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", str23);
                                return jSONObjectR4;
                            }
                            if (c7954tb4.e instanceof C4741hb1) {
                                c6347nb1 = ((C7151qb1) c7151qb1).a;
                                if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                    c1567Pb1 = c1567Pb1;
                                    if (i5 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1567Pb1.R = r5;
                                    c1567Pb1.S = c7954tb4;
                                    Boolean bool11 = bool3;
                                    c1567Pb1.T = bool11;
                                    c1567Pb1.U = c0320Db3;
                                    c1567Pb1.V = str22;
                                    c1567Pb1.W = c7151qb1;
                                    c1567Pb1.b0 = 7;
                                    String str516 = c6347nb1.a;
                                    str15 = str17;
                                    str28 = str22;
                                    str43 = str21;
                                    bool4 = bool11;
                                    c0320Db8 = c0320Db3;
                                    objK2 = r5.k(c7954tb4, null, z, str516, c1567Pb1);
                                    xu2 = xu;
                                    if (objK2 != xu2) {
                                        c7954tb5 = c7954tb4;
                                        abstractC7686sb1 = c7151qb1;
                                        str29 = str28;
                                        r7 = r5;
                                        jSONObject2 = (JSONObject) objK2;
                                        if (jSONObject2 != null) {
                                            return jSONObject2;
                                        }
                                        c0320Db7 = c0320Db8;
                                        bool = bool4;
                                        String str517 = str29;
                                        c7151qb1 = abstractC7686sb1;
                                        c7954tb4 = c7954tb5;
                                        str27 = str517;
                                        r6 = r7;
                                        c7151qb2 = (C7151qb1) c7151qb1;
                                        C6347nb1 c6347nb8 = c7151qb2.a;
                                        String str518 = c6347nb8.a;
                                        list4 = c6347nb8.b;
                                        if (1 <= AbstractC6820pM.f(list4)) {
                                            obj10 = list4.get(1);
                                        } else {
                                            obj10 = c7151qb2.a.a;
                                        }
                                        c0320Db5 = new C0320Db1(str518, (String) obj10);
                                        c0320Db3 = c0320Db7;
                                        str16 = str27;
                                        c7954tb4 = c7954tb4;
                                        r4 = r6;
                                    }
                                }
                                return xu2;
                            }
                            str27 = str22;
                            str15 = str17;
                            str43 = str21;
                            xu2 = xu;
                            c1567Pb1 = c1567Pb1;
                            c0320Db7 = c0320Db3;
                            bool = bool3;
                            r6 = r5;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb9 = c7151qb2.a;
                            String str519 = c6347nb9.a;
                            list4 = c6347nb9.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str519, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                        }
                        str31 = c0320Db3.a;
                        str32 = c0320Db5.a;
                        if (AbstractC2894ag3.b(str32, str31)) {
                            jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                            if (AbstractC8011tn2.o(str42)) {
                                return jSONObjectR8;
                            }
                            jSONObjectR8.put("_reason", str42);
                            return jSONObjectR8;
                        }
                        obj7 = "voice_guardian";
                        str33 = str43;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                            obj4 = obj4;
                            if (AbstractC2894ag3.b(str32, obj4)) {
                                C9238yN2 c9238yN4 = C9238yN2.a;
                                nu1 = Boolean.valueOf(C9238yN2.y());
                                bool5 = Boolean.FALSE;
                                z6 = nu1 instanceof NU1;
                                obj9 = nu1;
                                if (z6) {
                                    obj9 = bool5;
                                }
                                if (!((Boolean) obj9).booleanValue()) {
                                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                    if (AbstractC8011tn2.o(str15)) {
                                        return jSONObjectR7;
                                    }
                                    jSONObjectR7.put("_reason", str15);
                                    return jSONObjectR7;
                                }
                            } else {
                                obj4 = obj4;
                            }
                        }
                        List list111 = AbstractC0216Cb1.a;
                        zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                        context = r4.a;
                        if (zEquals) {
                            Ke3.d(context, "keep_guardian_monitor", true);
                        }
                        obj8 = obj13;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                            gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                            Set set3 = CC2.a;
                            if (!CC2.a(gb2, EnumC3872eL1.P)) {
                                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR6;
                                }
                                jSONObjectR6.put("_reason", "blocked_by_policy");
                                return jSONObjectR6;
                            }
                        }
                        c1567Pb1.R = r4;
                        c1567Pb1.S = c7954tb4;
                        c1567Pb1.T = c0320Db3;
                        c1567Pb1.U = str16;
                        c1567Pb1.V = c0320Db5;
                        c1567Pb1.W = null;
                        c1567Pb1.Y = zEquals;
                        c1567Pb1.b0 = 8;
                        if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                            r22 = r4;
                            z5 = zEquals;
                            c7954tb6 = c7954tb4;
                            r9 = r22;
                            c0320Db10 = c0320Db3;
                            str34 = str16;
                            c0320Db9 = c0320Db5;
                            nu2 = UG2.a;
                            c1567Pb1.R = r9;
                            c1567Pb1.S = c7954tb6;
                            c1567Pb1.T = c0320Db10;
                            c1567Pb1.U = str34;
                            c1567Pb1.V = c0320Db9;
                            c1567Pb1.W = nu2;
                            c1567Pb1.Y = z5;
                            c1567Pb1.b0 = 9;
                            objG3 = r9.g(c7954tb6, c1567Pb1);
                            if (objG3 != xu2) {
                                c0320Db11 = c0320Db9;
                                c7954tb7 = c7954tb6;
                                objG4 = objG3;
                                r9 = r9;
                                nu3 = (C0320Db1) objG4;
                                r10 = r9;
                                obj11 = nu3;
                                if (obj11 instanceof NU1) {
                                    obj11 = null;
                                }
                                c0320Db12 = (C0320Db1) obj11;
                                if (!(nu2 instanceof NU1)) {
                                    z7 = false;
                                } else {
                                    if (c0320Db12 != null) {
                                        str41 = c0320Db12.a;
                                    } else {
                                        str41 = null;
                                    }
                                    if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                }
                                File file5 = AbstractC3806e6.a;
                                String str612 = c7954tb7.a;
                                i6 = c7954tb7.f;
                                if (i6 == 1) {
                                    str35 = "NOW";
                                } else if (i6 == 2) {
                                    str35 = "NEXT_SESSION";
                                } else {
                                    if (i6 != 3) {
                                        throw null;
                                    }
                                    str35 = "NEXT_BOOT";
                                }
                                String lowerCase5 = str35.toLowerCase(Locale.ROOT);
                                z8 = z5;
                                StringBuilder sb10 = new StringBuilder("SETTINGS set key=");
                                sb10.append(str612);
                                sb10.append(" ok=");
                                sb10.append(z7);
                                sb10.append(" applies=");
                                AbstractC0094Ax.y(sb10, lowerCase5);
                                str36 = c7954tb7.b;
                                if (!z7) {
                                    if (c0320Db12 != null) {
                                        str40 = c0320Db10.b;
                                    } else {
                                        str40 = c0320Db10.b;
                                    }
                                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                    if (AbstractC8011tn2.o("error")) {
                                        return jSONObjectR9;
                                    }
                                    jSONObjectR9.put("_reason", "error");
                                    return jSONObjectR9;
                                }
                                str37 = c7954tb7.a;
                                switch (str37.hashCode()) {
                                    case -2076339863:
                                        if (!str37.equals("battery_saver_wake_word")) {
                                        }
                                        break;
                                    case -1613589672:
                                        if (str37.equals("language")) {
                                            strE = str45;
                                        } else {
                                            Object obj19 = BG2.a;
                                            Context context6 = r10.a;
                                            C8128uE0 c8128uE4 = EnumC8942xG2.P;
                                            strA = BG2.a(context6);
                                            c8128uE4.getClass();
                                            if (C8128uE0.f(strA) == null) {
                                                strE = " App ki screens bhi isi bhasha me ho gayi.";
                                            } else {
                                                strE = str45;
                                            }
                                        }
                                        break;
                                    case -1186110119:
                                        if (!str37.equals("auto_update")) {
                                        }
                                        break;
                                    case -870907421:
                                        if (!str37.equals("battery_saver")) {
                                        }
                                        break;
                                    case -209667601:
                                        if (str37.equals(obj3)) {
                                            strE = str45;
                                        } else {
                                            strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                        }
                                        break;
                                    case -163871951:
                                        if (str37.equals("recording_mode")) {
                                            strE = str45;
                                        } else {
                                            strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                        }
                                        break;
                                    case 112386354:
                                        if (str37.equals(str33)) {
                                            strE = str45;
                                        } else {
                                            if (str34 != null) {
                                                strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                            } else {
                                                strH = str45;
                                            }
                                            nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                            bool6 = Boolean.FALSE;
                                            z9 = nu4 instanceof NU1;
                                            obj12 = nu4;
                                            if (z9) {
                                                obj12 = bool6;
                                            }
                                            if (((Boolean) obj12).booleanValue()) {
                                                str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                            } else {
                                                str38 = str45;
                                            }
                                            strE = AbstractC3708dj.j(strH, str38);
                                        }
                                        break;
                                    case 253745996:
                                        if (str37.equals(obj8)) {
                                            strE = str45;
                                        } else {
                                            strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                        }
                                        break;
                                    case 757362655:
                                        if (str37.equals("conversation_mode")) {
                                            strE = str45;
                                        } else {
                                            strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                        }
                                        break;
                                    case 1317356030:
                                        if (str37.equals(obj7)) {
                                            strE = str45;
                                        } else {
                                            strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                        }
                                        break;
                                    default:
                                        strE = str45;
                                        break;
                                }
                                String str613 = c0320Db10.b;
                                String str614 = c0320Db12.b;
                                List list112 = AbstractC0216Cb1.a;
                                iC2 = AbstractC0094Ax.C(i6);
                                if (iC2 == 0) {
                                    str39 = "Abhi se lagu.";
                                } else if (iC2 == 1) {
                                    str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                                } else {
                                    if (iC2 != 2) {
                                        throw new C6288nN();
                                    }
                                    str39 = "Ye phone agli baar restart hone pe kaam karega.";
                                }
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str613, " → "), str614, ". ", str39, strE), true);
                            }
                        }
                        return xu2;
                    }
                    str14 = " pehle se hi ";
                    str15 = str44;
                    boolean zB6 = AbstractC2894ag3.b(bool, Boolean.TRUE);
                    r8.getClass();
                    String strL2 = l(zB6);
                    c0320Db4 = new C0320Db1(strL2, strL2);
                    str16 = null;
                    ?? r36 = r8;
                    c0320Db5 = c0320Db4;
                    r4 = r36;
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            C9238yN2 c9238yN5 = C9238yN2.a;
                            nu1 = Boolean.valueOf(C9238yN2.y());
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list113 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set4 = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    c1567Pb1.R = r4;
                    c1567Pb1.S = c7954tb4;
                    c1567Pb1.T = c0320Db3;
                    c1567Pb1.U = str16;
                    c1567Pb1.V = c0320Db5;
                    c1567Pb1.W = null;
                    c1567Pb1.Y = zEquals;
                    c1567Pb1.b0 = 8;
                    if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                        r22 = r4;
                        z5 = zEquals;
                        c7954tb6 = c7954tb4;
                        r9 = r22;
                        c0320Db10 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = UG2.a;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file6 = AbstractC3806e6.a;
                            String str615 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase6 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb11 = new StringBuilder("SETTINGS set key=");
                            sb11.append(str615);
                            sb11.append(" ok=");
                            sb11.append(z7);
                            sb11.append(" applies=");
                            AbstractC0094Ax.y(sb11, lowerCase6);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj110 = BG2.a;
                                        Context context7 = r10.a;
                                        C8128uE0 c8128uE5 = EnumC8942xG2.P;
                                        strA = BG2.a(context7);
                                        c8128uE5.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str616 = c0320Db10.b;
                            String str617 = c0320Db12.b;
                            List list114 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str616, " → "), str617, ". ", str39, strE), true);
                        }
                    }
                    return xu2;
                }
                str8 = str4;
                bool = boolJ;
                i2 = 0;
                str9 = str3;
                r1 = c2191Vb2;
                c7954tb2 = c7954tb1B;
                if (c7954tb2.e instanceof C4741hb1) {
                    c1567Pb1.R = r1;
                    c1567Pb1.S = str9;
                    c1567Pb1.T = str8;
                    c1567Pb1.U = c7954tb2;
                    c1567Pb1.V = bool;
                    c1567Pb1.X = i2;
                    c1567Pb1.b0 = 4;
                    str10 = str7;
                    r25 = i2;
                    obj3 = obj;
                    bool2 = bool;
                    str12 = str8;
                    obj4 = obj2;
                    objK = r1.k(c7954tb2, bool, r25, null, c1567Pb1);
                    if (objK == xu2) {
                        return xu2;
                    }
                    c7954tb3 = c7954tb2;
                    obj5 = objK;
                    bool = bool2;
                    i4 = r25 == true ? 1 : 0;
                    r2 = r1;
                    str11 = str9;
                    jSONObject = (JSONObject) obj5;
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                    str8 = str12;
                    i3 = i4;
                    r0 = r2;
                } else {
                    str42 = "nothing_to_do";
                    str44 = "needs_input";
                    obj13 = obj13;
                    obj3 = obj;
                    obj4 = obj2;
                    str10 = str7;
                    int i11 = i2;
                    str11 = str9;
                    c7954tb3 = c7954tb2;
                    i3 = i11;
                    r0 = r1;
                }
                c1567Pb1.R = r0;
                c1567Pb1.S = str11;
                c1567Pb1.T = str8;
                c1567Pb1.U = c7954tb3;
                c1567Pb1.V = bool;
                c1567Pb1.X = i3 == true ? 1 : 0;
                c1567Pb1.b0 = 5;
                objG2 = r0.g(c7954tb3, c1567Pb1);
                if (objG2 == xu2) {
                    return xu2;
                }
                String str411 = str11;
                r8 = r0;
                c7954tb4 = c7954tb3;
                str13 = str411;
                c0320Db3 = (C0320Db1) objG2;
                if (c0320Db3 == null) {
                    r8.getClass();
                    return r(str13);
                }
                iC = AbstractC0094Ax.C(c7954tb4.d);
                if (iC != 0) {
                    str14 = " pehle se hi ";
                    if (iC == 1) {
                        if (iC == 2) {
                            throw new C6288nN();
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        strP0 = AbstractC5868ln2.p0(30, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str8).toString(), '\"', '\'')).toString());
                        if (strP0.length() == 0) {
                            jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), c7954tb4.b, " kya rakhna hai?"), false);
                            if (AbstractC8011tn2.o(str44)) {
                                return jSONObjectR3;
                            }
                            jSONObjectR3.put("_reason", str44);
                            return jSONObjectR3;
                        }
                        str18 = str44;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj13)) {
                        }
                        C0320Db1 c0320Db17 = new C0320Db1(strP0, strP0);
                        obj3 = obj3;
                        str45 = "";
                        r4 = r8;
                        c0320Db5 = c0320Db17;
                        c0320Db3 = c0320Db3;
                        obj13 = obj13;
                        str43 = str43;
                        str16 = null;
                        c7954tb4 = c7954tb4;
                        str15 = str18;
                        xu2 = xu2;
                        c1567Pb1 = c1567Pb1;
                        break;
                    } else {
                        str17 = str44;
                        c1567Pb1.R = r8;
                        c1567Pb1.S = str8;
                        c1567Pb1.T = c7954tb4;
                        c1567Pb1.U = bool;
                        c1567Pb1.V = c0320Db3;
                        c1567Pb1.X = i3;
                        c1567Pb1.b0 = 6;
                        listM = r8.m(c7954tb4);
                        if (listM == xu2) {
                            return xu2;
                        }
                        i5 = i3;
                        ?? r37 = r8;
                        obj6 = listM;
                        r5 = r37;
                        list = (List) obj6;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                            str45 = "";
                            zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                            list3 = AbstractC0216Cb1.k;
                            if (zB2) {
                                abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                            } else {
                                abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                            }
                        } else {
                            str45 = "";
                            abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                        }
                        str19 = c7954tb4.a;
                        str20 = str43;
                        if (AbstractC2894ag3.b(str19, str20)) {
                            str21 = str20;
                            if (!(abstractC7686sb1K instanceof C7151qb1)) {
                                Map map3 = AbstractC6392nk2.a;
                                if (str8 == null) {
                                    str30 = str45;
                                } else {
                                    str30 = str8;
                                }
                                strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                                length = strD.length();
                                abstractC7686sb1K = abstractC7686sb1K;
                                c0112Bb1 = C0112Bb1.b;
                                obj13 = obj13;
                                c0112Bb2 = C0112Bb1.c;
                                if (length == 0) {
                                    str19 = str19;
                                    c9562zb1 = c0112Bb1;
                                    c1567Pb1 = c1567Pb1;
                                    bool3 = bool;
                                    xu = xu2;
                                } else {
                                    str19 = str19;
                                    xu = xu2;
                                    bool3 = bool;
                                    setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                                    z2 = setT0 instanceof Collection;
                                    if (z2) {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                List list115 = AbstractC4640hC1.a;
                                boolean zB7 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                                z3 = c9562zb1 instanceof C9562zb1;
                                if (!z3) {
                                }
                                if (c9562zb1 instanceof C0008Ab1) {
                                    List list116 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                                    if (c6347nb1H == null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (z3) {
                                    c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                                    if (c0008Ab1M2 != null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    } else {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (c9562zb1.equals(c0112Bb1)) {
                                    List list117 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                } else {
                                    if (!c9562zb1.equals(c0112Bb2)) {
                                        throw new C6288nN();
                                    }
                                    c6347nb1H = null;
                                }
                                break;
                            }
                            if (c6347nb1H != null) {
                                if (str8 == null) {
                                    str22 = str45;
                                } else {
                                    str22 = str8;
                                }
                                if (AbstractC8011tn2.o(str22)) {
                                    str22 = "next";
                                }
                            } else {
                                str22 = null;
                            }
                            if (c6347nb1H != null) {
                                c7151qb1 = new C7151qb1(c6347nb1H);
                            } else {
                                c7151qb1 = abstractC7686sb1K;
                            }
                            if (c7151qb1 instanceof C7151qb1) {
                                str23 = str17;
                                c0320Db6 = c0320Db3;
                                str24 = str21;
                                if (c7151qb1 instanceof C7418rb1) {
                                    if (str8 == null) {
                                        str26 = str45;
                                    } else {
                                        str26 = str8;
                                    }
                                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                    if (AbstractC8011tn2.o("ambiguous")) {
                                        return jSONObjectR5;
                                    }
                                    jSONObjectR5.put("_reason", "ambiguous");
                                    return jSONObjectR5;
                                }
                                if (c7151qb1.equals(C6883pb1.a)) {
                                    throw new C6288nN();
                                }
                                if (str8 == null) {
                                    str8 = str45;
                                }
                                String strQ6 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                String str5110 = c0320Db6.b;
                                if (AbstractC2894ag3.b(str19, str24)) {
                                    str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                } else {
                                    str25 = str45;
                                }
                                StringBuilder sb12 = new StringBuilder();
                                AbstractC0707Gu0.p(sb12, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                AbstractC0707Gu0.p(sb12, strQ6, ". (Abhi: ", str5110, ")");
                                sb12.append(str25);
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb12.toString(), false);
                                if (AbstractC8011tn2.o(str23)) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", str23);
                                return jSONObjectR4;
                            }
                            if (c7954tb4.e instanceof C4741hb1) {
                                c6347nb1 = ((C7151qb1) c7151qb1).a;
                                if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                    c1567Pb1 = c1567Pb1;
                                    if (i5 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1567Pb1.R = r5;
                                    c1567Pb1.S = c7954tb4;
                                    Boolean bool12 = bool3;
                                    c1567Pb1.T = bool12;
                                    c1567Pb1.U = c0320Db3;
                                    c1567Pb1.V = str22;
                                    c1567Pb1.W = c7151qb1;
                                    c1567Pb1.b0 = 7;
                                    String str5111 = c6347nb1.a;
                                    str15 = str17;
                                    str28 = str22;
                                    str43 = str21;
                                    bool4 = bool12;
                                    c0320Db8 = c0320Db3;
                                    objK2 = r5.k(c7954tb4, null, z, str5111, c1567Pb1);
                                    xu2 = xu;
                                    if (objK2 != xu2) {
                                        c7954tb5 = c7954tb4;
                                        abstractC7686sb1 = c7151qb1;
                                        str29 = str28;
                                        r7 = r5;
                                        jSONObject2 = (JSONObject) objK2;
                                        if (jSONObject2 != null) {
                                            return jSONObject2;
                                        }
                                        c0320Db7 = c0320Db8;
                                        bool = bool4;
                                        String str5112 = str29;
                                        c7151qb1 = abstractC7686sb1;
                                        c7954tb4 = c7954tb5;
                                        str27 = str5112;
                                        r6 = r7;
                                        c7151qb2 = (C7151qb1) c7151qb1;
                                        C6347nb1 c6347nb10 = c7151qb2.a;
                                        String str5113 = c6347nb10.a;
                                        list4 = c6347nb10.b;
                                        if (1 <= AbstractC6820pM.f(list4)) {
                                            obj10 = list4.get(1);
                                        } else {
                                            obj10 = c7151qb2.a.a;
                                        }
                                        c0320Db5 = new C0320Db1(str5113, (String) obj10);
                                        c0320Db3 = c0320Db7;
                                        str16 = str27;
                                        c7954tb4 = c7954tb4;
                                        r4 = r6;
                                    }
                                }
                                return xu2;
                            }
                            str27 = str22;
                            str15 = str17;
                            str43 = str21;
                            xu2 = xu;
                            c1567Pb1 = c1567Pb1;
                            c0320Db7 = c0320Db3;
                            bool = bool3;
                            r6 = r5;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb11 = c7151qb2.a;
                            String str5114 = c6347nb11.a;
                            list4 = c6347nb11.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str5114, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                        } else {
                            str21 = str20;
                        }
                        bool3 = bool;
                        xu = xu2;
                        obj13 = obj13;
                        c6347nb1H = null;
                        if (c6347nb1H != null) {
                            if (str8 == null) {
                                str22 = str45;
                            } else {
                                str22 = str8;
                            }
                            if (AbstractC8011tn2.o(str22)) {
                                str22 = "next";
                            }
                        } else {
                            str22 = null;
                        }
                        if (c6347nb1H != null) {
                            c7151qb1 = new C7151qb1(c6347nb1H);
                        } else {
                            c7151qb1 = abstractC7686sb1K;
                        }
                        if (c7151qb1 instanceof C7151qb1) {
                            str23 = str17;
                            c0320Db6 = c0320Db3;
                            str24 = str21;
                            if (c7151qb1 instanceof C7418rb1) {
                                if (str8 == null) {
                                    str26 = str45;
                                } else {
                                    str26 = str8;
                                }
                                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                if (AbstractC8011tn2.o("ambiguous")) {
                                    return jSONObjectR5;
                                }
                                jSONObjectR5.put("_reason", "ambiguous");
                                return jSONObjectR5;
                            }
                            if (c7151qb1.equals(C6883pb1.a)) {
                                throw new C6288nN();
                            }
                            if (str8 == null) {
                                str8 = str45;
                            }
                            String strQ7 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                            String str5115 = c0320Db6.b;
                            if (AbstractC2894ag3.b(str19, str24)) {
                                str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                            } else {
                                str25 = str45;
                            }
                            StringBuilder sb13 = new StringBuilder();
                            AbstractC0707Gu0.p(sb13, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                            AbstractC0707Gu0.p(sb13, strQ7, ". (Abhi: ", str5115, ")");
                            sb13.append(str25);
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb13.toString(), false);
                            if (AbstractC8011tn2.o(str23)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", str23);
                            return jSONObjectR4;
                        }
                        if (c7954tb4.e instanceof C4741hb1) {
                            c6347nb1 = ((C7151qb1) c7151qb1).a;
                            if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                c1567Pb1 = c1567Pb1;
                                if (i5 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1567Pb1.R = r5;
                                c1567Pb1.S = c7954tb4;
                                Boolean bool13 = bool3;
                                c1567Pb1.T = bool13;
                                c1567Pb1.U = c0320Db3;
                                c1567Pb1.V = str22;
                                c1567Pb1.W = c7151qb1;
                                c1567Pb1.b0 = 7;
                                String str5116 = c6347nb1.a;
                                str15 = str17;
                                str28 = str22;
                                str43 = str21;
                                bool4 = bool13;
                                c0320Db8 = c0320Db3;
                                objK2 = r5.k(c7954tb4, null, z, str5116, c1567Pb1);
                                xu2 = xu;
                                if (objK2 != xu2) {
                                    c7954tb5 = c7954tb4;
                                    abstractC7686sb1 = c7151qb1;
                                    str29 = str28;
                                    r7 = r5;
                                    jSONObject2 = (JSONObject) objK2;
                                    if (jSONObject2 != null) {
                                        return jSONObject2;
                                    }
                                    c0320Db7 = c0320Db8;
                                    bool = bool4;
                                    String str5117 = str29;
                                    c7151qb1 = abstractC7686sb1;
                                    c7954tb4 = c7954tb5;
                                    str27 = str5117;
                                    r6 = r7;
                                    c7151qb2 = (C7151qb1) c7151qb1;
                                    C6347nb1 c6347nb12 = c7151qb2.a;
                                    String str5118 = c6347nb12.a;
                                    list4 = c6347nb12.b;
                                    if (1 <= AbstractC6820pM.f(list4)) {
                                        obj10 = list4.get(1);
                                    } else {
                                        obj10 = c7151qb2.a.a;
                                    }
                                    c0320Db5 = new C0320Db1(str5118, (String) obj10);
                                    c0320Db3 = c0320Db7;
                                    str16 = str27;
                                    c7954tb4 = c7954tb4;
                                    r4 = r6;
                                }
                            }
                            return xu2;
                        }
                        str27 = str22;
                        str15 = str17;
                        str43 = str21;
                        xu2 = xu;
                        c1567Pb1 = c1567Pb1;
                        c0320Db7 = c0320Db3;
                        bool = bool3;
                        r6 = r5;
                        c7151qb2 = (C7151qb1) c7151qb1;
                        C6347nb1 c6347nb13 = c7151qb2.a;
                        String str5119 = c6347nb13.a;
                        list4 = c6347nb13.b;
                        if (1 <= AbstractC6820pM.f(list4)) {
                            obj10 = list4.get(1);
                        } else {
                            obj10 = c7151qb2.a.a;
                        }
                        c0320Db5 = new C0320Db1(str5119, (String) obj10);
                        c0320Db3 = c0320Db7;
                        str16 = str27;
                        c7954tb4 = c7954tb4;
                        r4 = r6;
                    }
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            C9238yN2 c9238yN6 = C9238yN2.a;
                            nu1 = Boolean.valueOf(C9238yN2.y());
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list118 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set5 = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    c1567Pb1.R = r4;
                    c1567Pb1.S = c7954tb4;
                    c1567Pb1.T = c0320Db3;
                    c1567Pb1.U = str16;
                    c1567Pb1.V = c0320Db5;
                    c1567Pb1.W = null;
                    c1567Pb1.Y = zEquals;
                    c1567Pb1.b0 = 8;
                    if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                        r22 = r4;
                        z5 = zEquals;
                        c7954tb6 = c7954tb4;
                        r9 = r22;
                        c0320Db10 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = UG2.a;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file7 = AbstractC3806e6.a;
                            String str618 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase7 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb14 = new StringBuilder("SETTINGS set key=");
                            sb14.append(str618);
                            sb14.append(" ok=");
                            sb14.append(z7);
                            sb14.append(" applies=");
                            AbstractC0094Ax.y(sb14, lowerCase7);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj111 = BG2.a;
                                        Context context8 = r10.a;
                                        C8128uE0 c8128uE6 = EnumC8942xG2.P;
                                        strA = BG2.a(context8);
                                        c8128uE6.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str619 = c0320Db10.b;
                            String str6110 = c0320Db12.b;
                            List list119 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str619, " → "), str6110, ". ", str39, strE), true);
                        }
                    }
                    return xu2;
                }
                str14 = " pehle se hi ";
                str15 = str44;
                boolean zB8 = AbstractC2894ag3.b(bool, Boolean.TRUE);
                r8.getClass();
                String strL3 = l(zB8);
                c0320Db4 = new C0320Db1(strL3, strL3);
                str16 = null;
                ?? r38 = r8;
                c0320Db5 = c0320Db4;
                r4 = r38;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN7 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list1110 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set6 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file8 = AbstractC3806e6.a;
                        String str6111 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase8 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb15 = new StringBuilder("SETTINGS set key=");
                        sb15.append(str6111);
                        sb15.append(" ok=");
                        sb15.append(z7);
                        sb15.append(" applies=");
                        AbstractC0094Ax.y(sb15, lowerCase8);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj112 = BG2.a;
                                    Context context9 = r10.a;
                                    C8128uE0 c8128uE7 = EnumC8942xG2.P;
                                    strA = BG2.a(context9);
                                    c8128uE7.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str6112 = c0320Db10.b;
                        String str6113 = c0320Db12.b;
                        List list1111 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str6112, " → "), str6113, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 3:
                Boolean bool14 = (Boolean) c1567Pb1.V;
                c7954tb1B = (C7954tb1) c1567Pb1.U;
                String str72 = (String) c1567Pb1.T;
                String str73 = (String) c1567Pb1.S;
                c2191Vb2 = (C2191Vb1) c1567Pb1.R;
                Gg3.i(objG4);
                str7 = " hai — kuch nahi badla.";
                obj = "voice_engine";
                obj2 = "on";
                str43 = "voice";
                boolJ = bool14;
                str4 = str72;
                objN = objG4;
                str3 = str73;
                if (((Boolean) objN).booleanValue()) {
                    str8 = str4;
                    bool = boolJ;
                    i2 = 1;
                } else {
                    str8 = str4;
                    bool = boolJ;
                    i2 = 0;
                }
                str9 = str3;
                r1 = c2191Vb2;
                c7954tb2 = c7954tb1B;
                if (c7954tb2.e instanceof C4741hb1) {
                    c1567Pb1.R = r1;
                    c1567Pb1.S = str9;
                    c1567Pb1.T = str8;
                    c1567Pb1.U = c7954tb2;
                    c1567Pb1.V = bool;
                    c1567Pb1.X = i2;
                    c1567Pb1.b0 = 4;
                    str10 = str7;
                    r25 = i2;
                    obj3 = obj;
                    bool2 = bool;
                    str12 = str8;
                    obj4 = obj2;
                    objK = r1.k(c7954tb2, bool, r25, null, c1567Pb1);
                    if (objK == xu2) {
                        return xu2;
                    }
                    c7954tb3 = c7954tb2;
                    obj5 = objK;
                    bool = bool2;
                    i4 = r25 == true ? 1 : 0;
                    r2 = r1;
                    str11 = str9;
                    jSONObject = (JSONObject) obj5;
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                    str8 = str12;
                    i3 = i4;
                    r0 = r2;
                } else {
                    str42 = "nothing_to_do";
                    str44 = "needs_input";
                    obj13 = obj13;
                    obj3 = obj;
                    obj4 = obj2;
                    str10 = str7;
                    int i12 = i2;
                    str11 = str9;
                    c7954tb3 = c7954tb2;
                    i3 = i12;
                    r0 = r1;
                }
                c1567Pb1.R = r0;
                c1567Pb1.S = str11;
                c1567Pb1.T = str8;
                c1567Pb1.U = c7954tb3;
                c1567Pb1.V = bool;
                c1567Pb1.X = i3 == true ? 1 : 0;
                c1567Pb1.b0 = 5;
                objG2 = r0.g(c7954tb3, c1567Pb1);
                if (objG2 == xu2) {
                    return xu2;
                }
                String str412 = str11;
                r8 = r0;
                c7954tb4 = c7954tb3;
                str13 = str412;
                c0320Db3 = (C0320Db1) objG2;
                if (c0320Db3 == null) {
                    r8.getClass();
                    return r(str13);
                }
                iC = AbstractC0094Ax.C(c7954tb4.d);
                if (iC != 0) {
                    str14 = " pehle se hi ";
                    if (iC == 1) {
                        if (iC == 2) {
                            throw new C6288nN();
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        strP0 = AbstractC5868ln2.p0(30, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str8).toString(), '\"', '\'')).toString());
                        if (strP0.length() == 0) {
                            jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), c7954tb4.b, " kya rakhna hai?"), false);
                            if (AbstractC8011tn2.o(str44)) {
                                return jSONObjectR3;
                            }
                            jSONObjectR3.put("_reason", str44);
                            return jSONObjectR3;
                        }
                        str18 = str44;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj13)) {
                        }
                        C0320Db1 c0320Db18 = new C0320Db1(strP0, strP0);
                        obj3 = obj3;
                        str45 = "";
                        r4 = r8;
                        c0320Db5 = c0320Db18;
                        c0320Db3 = c0320Db3;
                        obj13 = obj13;
                        str43 = str43;
                        str16 = null;
                        c7954tb4 = c7954tb4;
                        str15 = str18;
                        xu2 = xu2;
                        c1567Pb1 = c1567Pb1;
                        break;
                    } else {
                        str17 = str44;
                        c1567Pb1.R = r8;
                        c1567Pb1.S = str8;
                        c1567Pb1.T = c7954tb4;
                        c1567Pb1.U = bool;
                        c1567Pb1.V = c0320Db3;
                        c1567Pb1.X = i3;
                        c1567Pb1.b0 = 6;
                        listM = r8.m(c7954tb4);
                        if (listM == xu2) {
                            return xu2;
                        }
                        i5 = i3;
                        ?? r39 = r8;
                        obj6 = listM;
                        r5 = r39;
                        list = (List) obj6;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                            str45 = "";
                            zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                            list3 = AbstractC0216Cb1.k;
                            if (zB2) {
                                abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                            } else {
                                abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                            }
                        } else {
                            str45 = "";
                            abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                        }
                        str19 = c7954tb4.a;
                        str20 = str43;
                        if (AbstractC2894ag3.b(str19, str20)) {
                            str21 = str20;
                            if (!(abstractC7686sb1K instanceof C7151qb1)) {
                                Map map4 = AbstractC6392nk2.a;
                                if (str8 == null) {
                                    str30 = str45;
                                } else {
                                    str30 = str8;
                                }
                                strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                                length = strD.length();
                                abstractC7686sb1K = abstractC7686sb1K;
                                c0112Bb1 = C0112Bb1.b;
                                obj13 = obj13;
                                c0112Bb2 = C0112Bb1.c;
                                if (length == 0) {
                                    str19 = str19;
                                    c9562zb1 = c0112Bb1;
                                    c1567Pb1 = c1567Pb1;
                                    bool3 = bool;
                                    xu = xu2;
                                } else {
                                    str19 = str19;
                                    xu = xu2;
                                    bool3 = bool;
                                    setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                                    z2 = setT0 instanceof Collection;
                                    if (z2) {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                List list1112 = AbstractC4640hC1.a;
                                boolean zB9 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                                z3 = c9562zb1 instanceof C9562zb1;
                                if (!z3) {
                                }
                                if (c9562zb1 instanceof C0008Ab1) {
                                    List list1113 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                                    if (c6347nb1H == null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (z3) {
                                    c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                                    if (c0008Ab1M2 != null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    } else {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (c9562zb1.equals(c0112Bb1)) {
                                    List list1114 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                } else {
                                    if (!c9562zb1.equals(c0112Bb2)) {
                                        throw new C6288nN();
                                    }
                                    c6347nb1H = null;
                                }
                                break;
                            }
                            if (c6347nb1H != null) {
                                if (str8 == null) {
                                    str22 = str45;
                                } else {
                                    str22 = str8;
                                }
                                if (AbstractC8011tn2.o(str22)) {
                                    str22 = "next";
                                }
                            } else {
                                str22 = null;
                            }
                            if (c6347nb1H != null) {
                                c7151qb1 = new C7151qb1(c6347nb1H);
                            } else {
                                c7151qb1 = abstractC7686sb1K;
                            }
                            if (c7151qb1 instanceof C7151qb1) {
                                str23 = str17;
                                c0320Db6 = c0320Db3;
                                str24 = str21;
                                if (c7151qb1 instanceof C7418rb1) {
                                    if (str8 == null) {
                                        str26 = str45;
                                    } else {
                                        str26 = str8;
                                    }
                                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                    if (AbstractC8011tn2.o("ambiguous")) {
                                        return jSONObjectR5;
                                    }
                                    jSONObjectR5.put("_reason", "ambiguous");
                                    return jSONObjectR5;
                                }
                                if (c7151qb1.equals(C6883pb1.a)) {
                                    throw new C6288nN();
                                }
                                if (str8 == null) {
                                    str8 = str45;
                                }
                                String strQ8 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                String str51110 = c0320Db6.b;
                                if (AbstractC2894ag3.b(str19, str24)) {
                                    str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                } else {
                                    str25 = str45;
                                }
                                StringBuilder sb16 = new StringBuilder();
                                AbstractC0707Gu0.p(sb16, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                AbstractC0707Gu0.p(sb16, strQ8, ". (Abhi: ", str51110, ")");
                                sb16.append(str25);
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb16.toString(), false);
                                if (AbstractC8011tn2.o(str23)) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", str23);
                                return jSONObjectR4;
                            }
                            if (c7954tb4.e instanceof C4741hb1) {
                                c6347nb1 = ((C7151qb1) c7151qb1).a;
                                if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                    c1567Pb1 = c1567Pb1;
                                    if (i5 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1567Pb1.R = r5;
                                    c1567Pb1.S = c7954tb4;
                                    Boolean bool15 = bool3;
                                    c1567Pb1.T = bool15;
                                    c1567Pb1.U = c0320Db3;
                                    c1567Pb1.V = str22;
                                    c1567Pb1.W = c7151qb1;
                                    c1567Pb1.b0 = 7;
                                    String str51111 = c6347nb1.a;
                                    str15 = str17;
                                    str28 = str22;
                                    str43 = str21;
                                    bool4 = bool15;
                                    c0320Db8 = c0320Db3;
                                    objK2 = r5.k(c7954tb4, null, z, str51111, c1567Pb1);
                                    xu2 = xu;
                                    if (objK2 != xu2) {
                                        c7954tb5 = c7954tb4;
                                        abstractC7686sb1 = c7151qb1;
                                        str29 = str28;
                                        r7 = r5;
                                        jSONObject2 = (JSONObject) objK2;
                                        if (jSONObject2 != null) {
                                            return jSONObject2;
                                        }
                                        c0320Db7 = c0320Db8;
                                        bool = bool4;
                                        String str51112 = str29;
                                        c7151qb1 = abstractC7686sb1;
                                        c7954tb4 = c7954tb5;
                                        str27 = str51112;
                                        r6 = r7;
                                        c7151qb2 = (C7151qb1) c7151qb1;
                                        C6347nb1 c6347nb14 = c7151qb2.a;
                                        String str51113 = c6347nb14.a;
                                        list4 = c6347nb14.b;
                                        if (1 <= AbstractC6820pM.f(list4)) {
                                            obj10 = list4.get(1);
                                        } else {
                                            obj10 = c7151qb2.a.a;
                                        }
                                        c0320Db5 = new C0320Db1(str51113, (String) obj10);
                                        c0320Db3 = c0320Db7;
                                        str16 = str27;
                                        c7954tb4 = c7954tb4;
                                        r4 = r6;
                                    }
                                }
                                return xu2;
                            }
                            str27 = str22;
                            str15 = str17;
                            str43 = str21;
                            xu2 = xu;
                            c1567Pb1 = c1567Pb1;
                            c0320Db7 = c0320Db3;
                            bool = bool3;
                            r6 = r5;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb15 = c7151qb2.a;
                            String str51114 = c6347nb15.a;
                            list4 = c6347nb15.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str51114, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                        } else {
                            str21 = str20;
                        }
                        bool3 = bool;
                        xu = xu2;
                        obj13 = obj13;
                        c6347nb1H = null;
                        if (c6347nb1H != null) {
                            if (str8 == null) {
                                str22 = str45;
                            } else {
                                str22 = str8;
                            }
                            if (AbstractC8011tn2.o(str22)) {
                                str22 = "next";
                            }
                        } else {
                            str22 = null;
                        }
                        if (c6347nb1H != null) {
                            c7151qb1 = new C7151qb1(c6347nb1H);
                        } else {
                            c7151qb1 = abstractC7686sb1K;
                        }
                        if (c7151qb1 instanceof C7151qb1) {
                            str23 = str17;
                            c0320Db6 = c0320Db3;
                            str24 = str21;
                            if (c7151qb1 instanceof C7418rb1) {
                                if (str8 == null) {
                                    str26 = str45;
                                } else {
                                    str26 = str8;
                                }
                                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                if (AbstractC8011tn2.o("ambiguous")) {
                                    return jSONObjectR5;
                                }
                                jSONObjectR5.put("_reason", "ambiguous");
                                return jSONObjectR5;
                            }
                            if (c7151qb1.equals(C6883pb1.a)) {
                                throw new C6288nN();
                            }
                            if (str8 == null) {
                                str8 = str45;
                            }
                            String strQ9 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                            String str51115 = c0320Db6.b;
                            if (AbstractC2894ag3.b(str19, str24)) {
                                str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                            } else {
                                str25 = str45;
                            }
                            StringBuilder sb17 = new StringBuilder();
                            AbstractC0707Gu0.p(sb17, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                            AbstractC0707Gu0.p(sb17, strQ9, ". (Abhi: ", str51115, ")");
                            sb17.append(str25);
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb17.toString(), false);
                            if (AbstractC8011tn2.o(str23)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", str23);
                            return jSONObjectR4;
                        }
                        if (c7954tb4.e instanceof C4741hb1) {
                            c6347nb1 = ((C7151qb1) c7151qb1).a;
                            if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                c1567Pb1 = c1567Pb1;
                                if (i5 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1567Pb1.R = r5;
                                c1567Pb1.S = c7954tb4;
                                Boolean bool16 = bool3;
                                c1567Pb1.T = bool16;
                                c1567Pb1.U = c0320Db3;
                                c1567Pb1.V = str22;
                                c1567Pb1.W = c7151qb1;
                                c1567Pb1.b0 = 7;
                                String str51116 = c6347nb1.a;
                                str15 = str17;
                                str28 = str22;
                                str43 = str21;
                                bool4 = bool16;
                                c0320Db8 = c0320Db3;
                                objK2 = r5.k(c7954tb4, null, z, str51116, c1567Pb1);
                                xu2 = xu;
                                if (objK2 != xu2) {
                                    c7954tb5 = c7954tb4;
                                    abstractC7686sb1 = c7151qb1;
                                    str29 = str28;
                                    r7 = r5;
                                    jSONObject2 = (JSONObject) objK2;
                                    if (jSONObject2 != null) {
                                        return jSONObject2;
                                    }
                                    c0320Db7 = c0320Db8;
                                    bool = bool4;
                                    String str51117 = str29;
                                    c7151qb1 = abstractC7686sb1;
                                    c7954tb4 = c7954tb5;
                                    str27 = str51117;
                                    r6 = r7;
                                    c7151qb2 = (C7151qb1) c7151qb1;
                                    C6347nb1 c6347nb16 = c7151qb2.a;
                                    String str51118 = c6347nb16.a;
                                    list4 = c6347nb16.b;
                                    if (1 <= AbstractC6820pM.f(list4)) {
                                        obj10 = list4.get(1);
                                    } else {
                                        obj10 = c7151qb2.a.a;
                                    }
                                    c0320Db5 = new C0320Db1(str51118, (String) obj10);
                                    c0320Db3 = c0320Db7;
                                    str16 = str27;
                                    c7954tb4 = c7954tb4;
                                    r4 = r6;
                                }
                            }
                            return xu2;
                        }
                        str27 = str22;
                        str15 = str17;
                        str43 = str21;
                        xu2 = xu;
                        c1567Pb1 = c1567Pb1;
                        c0320Db7 = c0320Db3;
                        bool = bool3;
                        r6 = r5;
                        c7151qb2 = (C7151qb1) c7151qb1;
                        C6347nb1 c6347nb17 = c7151qb2.a;
                        String str51119 = c6347nb17.a;
                        list4 = c6347nb17.b;
                        if (1 <= AbstractC6820pM.f(list4)) {
                            obj10 = list4.get(1);
                        } else {
                            obj10 = c7151qb2.a.a;
                        }
                        c0320Db5 = new C0320Db1(str51119, (String) obj10);
                        c0320Db3 = c0320Db7;
                        str16 = str27;
                        c7954tb4 = c7954tb4;
                        r4 = r6;
                    }
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            C9238yN2 c9238yN8 = C9238yN2.a;
                            nu1 = Boolean.valueOf(C9238yN2.y());
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list1115 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set7 = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    c1567Pb1.R = r4;
                    c1567Pb1.S = c7954tb4;
                    c1567Pb1.T = c0320Db3;
                    c1567Pb1.U = str16;
                    c1567Pb1.V = c0320Db5;
                    c1567Pb1.W = null;
                    c1567Pb1.Y = zEquals;
                    c1567Pb1.b0 = 8;
                    if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                        r22 = r4;
                        z5 = zEquals;
                        c7954tb6 = c7954tb4;
                        r9 = r22;
                        c0320Db10 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = UG2.a;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file9 = AbstractC3806e6.a;
                            String str6114 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase9 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb18 = new StringBuilder("SETTINGS set key=");
                            sb18.append(str6114);
                            sb18.append(" ok=");
                            sb18.append(z7);
                            sb18.append(" applies=");
                            AbstractC0094Ax.y(sb18, lowerCase9);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj113 = BG2.a;
                                        Context context10 = r10.a;
                                        C8128uE0 c8128uE8 = EnumC8942xG2.P;
                                        strA = BG2.a(context10);
                                        c8128uE8.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str6115 = c0320Db10.b;
                            String str6116 = c0320Db12.b;
                            List list1116 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str6115, " → "), str6116, ". ", str39, strE), true);
                        }
                    }
                    return xu2;
                }
                str14 = " pehle se hi ";
                str15 = str44;
                boolean zB10 = AbstractC2894ag3.b(bool, Boolean.TRUE);
                r8.getClass();
                String strL4 = l(zB10);
                c0320Db4 = new C0320Db1(strL4, strL4);
                str16 = null;
                ?? r310 = r8;
                c0320Db5 = c0320Db4;
                r4 = r310;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN9 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list1117 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set8 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file10 = AbstractC3806e6.a;
                        String str6117 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase10 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb19 = new StringBuilder("SETTINGS set key=");
                        sb19.append(str6117);
                        sb19.append(" ok=");
                        sb19.append(z7);
                        sb19.append(" applies=");
                        AbstractC0094Ax.y(sb19, lowerCase10);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj114 = BG2.a;
                                    Context context11 = r10.a;
                                    C8128uE0 c8128uE9 = EnumC8942xG2.P;
                                    strA = BG2.a(context11);
                                    c8128uE9.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str6118 = c0320Db10.b;
                        String str6119 = c0320Db12.b;
                        List list1118 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str6118, " → "), str6119, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 4:
                int i13 = c1567Pb1.X;
                Boolean bool17 = (Boolean) c1567Pb1.V;
                i4 = i13;
                C7954tb1 c7954tb8 = (C7954tb1) c1567Pb1.U;
                String str74 = (String) c1567Pb1.T;
                String str75 = (String) c1567Pb1.S;
                C2191Vb1 c2191Vb3 = (C2191Vb1) c1567Pb1.R;
                Gg3.i(objG4);
                str10 = " hai — kuch nahi badla.";
                obj4 = "on";
                str43 = "voice";
                c7954tb3 = c7954tb8;
                str12 = str74;
                obj5 = objG4;
                obj3 = "voice_engine";
                bool = bool17;
                str11 = str75;
                r2 = c2191Vb3;
                jSONObject = (JSONObject) obj5;
                if (jSONObject != null) {
                    return jSONObject;
                }
                str8 = str12;
                i3 = i4;
                r0 = r2;
                c1567Pb1.R = r0;
                c1567Pb1.S = str11;
                c1567Pb1.T = str8;
                c1567Pb1.U = c7954tb3;
                c1567Pb1.V = bool;
                c1567Pb1.X = i3 == true ? 1 : 0;
                c1567Pb1.b0 = 5;
                objG2 = r0.g(c7954tb3, c1567Pb1);
                if (objG2 == xu2) {
                    return xu2;
                }
                String str413 = str11;
                r8 = r0;
                c7954tb4 = c7954tb3;
                str13 = str413;
                c0320Db3 = (C0320Db1) objG2;
                if (c0320Db3 == null) {
                    r8.getClass();
                    return r(str13);
                }
                iC = AbstractC0094Ax.C(c7954tb4.d);
                if (iC != 0) {
                    str14 = " pehle se hi ";
                    if (iC == 1) {
                        if (iC == 2) {
                            throw new C6288nN();
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        strP0 = AbstractC5868ln2.p0(30, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str8).toString(), '\"', '\'')).toString());
                        if (strP0.length() == 0) {
                            jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), c7954tb4.b, " kya rakhna hai?"), false);
                            if (AbstractC8011tn2.o(str44)) {
                                return jSONObjectR3;
                            }
                            jSONObjectR3.put("_reason", str44);
                            return jSONObjectR3;
                        }
                        str18 = str44;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj13)) {
                        }
                        C0320Db1 c0320Db19 = new C0320Db1(strP0, strP0);
                        obj3 = obj3;
                        str45 = "";
                        r4 = r8;
                        c0320Db5 = c0320Db19;
                        c0320Db3 = c0320Db3;
                        obj13 = obj13;
                        str43 = str43;
                        str16 = null;
                        c7954tb4 = c7954tb4;
                        str15 = str18;
                        xu2 = xu2;
                        c1567Pb1 = c1567Pb1;
                        break;
                    } else {
                        str17 = str44;
                        c1567Pb1.R = r8;
                        c1567Pb1.S = str8;
                        c1567Pb1.T = c7954tb4;
                        c1567Pb1.U = bool;
                        c1567Pb1.V = c0320Db3;
                        c1567Pb1.X = i3;
                        c1567Pb1.b0 = 6;
                        listM = r8.m(c7954tb4);
                        if (listM == xu2) {
                            return xu2;
                        }
                        i5 = i3;
                        ?? r311 = r8;
                        obj6 = listM;
                        r5 = r311;
                        list = (List) obj6;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                            str45 = "";
                            zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                            list3 = AbstractC0216Cb1.k;
                            if (zB2) {
                                abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                            } else {
                                abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                            }
                        } else {
                            str45 = "";
                            abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                        }
                        str19 = c7954tb4.a;
                        str20 = str43;
                        if (AbstractC2894ag3.b(str19, str20)) {
                            str21 = str20;
                            if (!(abstractC7686sb1K instanceof C7151qb1)) {
                                Map map5 = AbstractC6392nk2.a;
                                if (str8 == null) {
                                    str30 = str45;
                                } else {
                                    str30 = str8;
                                }
                                strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                                length = strD.length();
                                abstractC7686sb1K = abstractC7686sb1K;
                                c0112Bb1 = C0112Bb1.b;
                                obj13 = obj13;
                                c0112Bb2 = C0112Bb1.c;
                                if (length == 0) {
                                    str19 = str19;
                                    c9562zb1 = c0112Bb1;
                                    c1567Pb1 = c1567Pb1;
                                    bool3 = bool;
                                    xu = xu2;
                                } else {
                                    str19 = str19;
                                    xu = xu2;
                                    bool3 = bool;
                                    setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                                    z2 = setT0 instanceof Collection;
                                    if (z2) {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                List list1119 = AbstractC4640hC1.a;
                                boolean zB11 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                                z3 = c9562zb1 instanceof C9562zb1;
                                if (!z3) {
                                }
                                if (c9562zb1 instanceof C0008Ab1) {
                                    List list11110 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                                    if (c6347nb1H == null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (z3) {
                                    c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                                    if (c0008Ab1M2 != null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    } else {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (c9562zb1.equals(c0112Bb1)) {
                                    List list11111 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                } else {
                                    if (!c9562zb1.equals(c0112Bb2)) {
                                        throw new C6288nN();
                                    }
                                    c6347nb1H = null;
                                }
                                break;
                            }
                            if (c6347nb1H != null) {
                                if (str8 == null) {
                                    str22 = str45;
                                } else {
                                    str22 = str8;
                                }
                                if (AbstractC8011tn2.o(str22)) {
                                    str22 = "next";
                                }
                            } else {
                                str22 = null;
                            }
                            if (c6347nb1H != null) {
                                c7151qb1 = new C7151qb1(c6347nb1H);
                            } else {
                                c7151qb1 = abstractC7686sb1K;
                            }
                            if (c7151qb1 instanceof C7151qb1) {
                                str23 = str17;
                                c0320Db6 = c0320Db3;
                                str24 = str21;
                                if (c7151qb1 instanceof C7418rb1) {
                                    if (str8 == null) {
                                        str26 = str45;
                                    } else {
                                        str26 = str8;
                                    }
                                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                    if (AbstractC8011tn2.o("ambiguous")) {
                                        return jSONObjectR5;
                                    }
                                    jSONObjectR5.put("_reason", "ambiguous");
                                    return jSONObjectR5;
                                }
                                if (c7151qb1.equals(C6883pb1.a)) {
                                    throw new C6288nN();
                                }
                                if (str8 == null) {
                                    str8 = str45;
                                }
                                String strQ10 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                String str511110 = c0320Db6.b;
                                if (AbstractC2894ag3.b(str19, str24)) {
                                    str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                } else {
                                    str25 = str45;
                                }
                                StringBuilder sb110 = new StringBuilder();
                                AbstractC0707Gu0.p(sb110, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                AbstractC0707Gu0.p(sb110, strQ10, ". (Abhi: ", str511110, ")");
                                sb110.append(str25);
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb110.toString(), false);
                                if (AbstractC8011tn2.o(str23)) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", str23);
                                return jSONObjectR4;
                            }
                            if (c7954tb4.e instanceof C4741hb1) {
                                c6347nb1 = ((C7151qb1) c7151qb1).a;
                                if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                    c1567Pb1 = c1567Pb1;
                                    if (i5 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1567Pb1.R = r5;
                                    c1567Pb1.S = c7954tb4;
                                    Boolean bool18 = bool3;
                                    c1567Pb1.T = bool18;
                                    c1567Pb1.U = c0320Db3;
                                    c1567Pb1.V = str22;
                                    c1567Pb1.W = c7151qb1;
                                    c1567Pb1.b0 = 7;
                                    String str511111 = c6347nb1.a;
                                    str15 = str17;
                                    str28 = str22;
                                    str43 = str21;
                                    bool4 = bool18;
                                    c0320Db8 = c0320Db3;
                                    objK2 = r5.k(c7954tb4, null, z, str511111, c1567Pb1);
                                    xu2 = xu;
                                    if (objK2 != xu2) {
                                        c7954tb5 = c7954tb4;
                                        abstractC7686sb1 = c7151qb1;
                                        str29 = str28;
                                        r7 = r5;
                                        jSONObject2 = (JSONObject) objK2;
                                        if (jSONObject2 != null) {
                                            return jSONObject2;
                                        }
                                        c0320Db7 = c0320Db8;
                                        bool = bool4;
                                        String str511112 = str29;
                                        c7151qb1 = abstractC7686sb1;
                                        c7954tb4 = c7954tb5;
                                        str27 = str511112;
                                        r6 = r7;
                                        c7151qb2 = (C7151qb1) c7151qb1;
                                        C6347nb1 c6347nb18 = c7151qb2.a;
                                        String str511113 = c6347nb18.a;
                                        list4 = c6347nb18.b;
                                        if (1 <= AbstractC6820pM.f(list4)) {
                                            obj10 = list4.get(1);
                                        } else {
                                            obj10 = c7151qb2.a.a;
                                        }
                                        c0320Db5 = new C0320Db1(str511113, (String) obj10);
                                        c0320Db3 = c0320Db7;
                                        str16 = str27;
                                        c7954tb4 = c7954tb4;
                                        r4 = r6;
                                    }
                                }
                                return xu2;
                            }
                            str27 = str22;
                            str15 = str17;
                            str43 = str21;
                            xu2 = xu;
                            c1567Pb1 = c1567Pb1;
                            c0320Db7 = c0320Db3;
                            bool = bool3;
                            r6 = r5;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb19 = c7151qb2.a;
                            String str511114 = c6347nb19.a;
                            list4 = c6347nb19.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str511114, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                        } else {
                            str21 = str20;
                        }
                        bool3 = bool;
                        xu = xu2;
                        obj13 = obj13;
                        c6347nb1H = null;
                        if (c6347nb1H != null) {
                            if (str8 == null) {
                                str22 = str45;
                            } else {
                                str22 = str8;
                            }
                            if (AbstractC8011tn2.o(str22)) {
                                str22 = "next";
                            }
                        } else {
                            str22 = null;
                        }
                        if (c6347nb1H != null) {
                            c7151qb1 = new C7151qb1(c6347nb1H);
                        } else {
                            c7151qb1 = abstractC7686sb1K;
                        }
                        if (c7151qb1 instanceof C7151qb1) {
                            str23 = str17;
                            c0320Db6 = c0320Db3;
                            str24 = str21;
                            if (c7151qb1 instanceof C7418rb1) {
                                if (str8 == null) {
                                    str26 = str45;
                                } else {
                                    str26 = str8;
                                }
                                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                if (AbstractC8011tn2.o("ambiguous")) {
                                    return jSONObjectR5;
                                }
                                jSONObjectR5.put("_reason", "ambiguous");
                                return jSONObjectR5;
                            }
                            if (c7151qb1.equals(C6883pb1.a)) {
                                throw new C6288nN();
                            }
                            if (str8 == null) {
                                str8 = str45;
                            }
                            String strQ11 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                            String str511115 = c0320Db6.b;
                            if (AbstractC2894ag3.b(str19, str24)) {
                                str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                            } else {
                                str25 = str45;
                            }
                            StringBuilder sb111 = new StringBuilder();
                            AbstractC0707Gu0.p(sb111, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                            AbstractC0707Gu0.p(sb111, strQ11, ". (Abhi: ", str511115, ")");
                            sb111.append(str25);
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb111.toString(), false);
                            if (AbstractC8011tn2.o(str23)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", str23);
                            return jSONObjectR4;
                        }
                        if (c7954tb4.e instanceof C4741hb1) {
                            c6347nb1 = ((C7151qb1) c7151qb1).a;
                            if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                c1567Pb1 = c1567Pb1;
                                if (i5 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1567Pb1.R = r5;
                                c1567Pb1.S = c7954tb4;
                                Boolean bool19 = bool3;
                                c1567Pb1.T = bool19;
                                c1567Pb1.U = c0320Db3;
                                c1567Pb1.V = str22;
                                c1567Pb1.W = c7151qb1;
                                c1567Pb1.b0 = 7;
                                String str511116 = c6347nb1.a;
                                str15 = str17;
                                str28 = str22;
                                str43 = str21;
                                bool4 = bool19;
                                c0320Db8 = c0320Db3;
                                objK2 = r5.k(c7954tb4, null, z, str511116, c1567Pb1);
                                xu2 = xu;
                                if (objK2 != xu2) {
                                    c7954tb5 = c7954tb4;
                                    abstractC7686sb1 = c7151qb1;
                                    str29 = str28;
                                    r7 = r5;
                                    jSONObject2 = (JSONObject) objK2;
                                    if (jSONObject2 != null) {
                                        return jSONObject2;
                                    }
                                    c0320Db7 = c0320Db8;
                                    bool = bool4;
                                    String str511117 = str29;
                                    c7151qb1 = abstractC7686sb1;
                                    c7954tb4 = c7954tb5;
                                    str27 = str511117;
                                    r6 = r7;
                                    c7151qb2 = (C7151qb1) c7151qb1;
                                    C6347nb1 c6347nb110 = c7151qb2.a;
                                    String str511118 = c6347nb110.a;
                                    list4 = c6347nb110.b;
                                    if (1 <= AbstractC6820pM.f(list4)) {
                                        obj10 = list4.get(1);
                                    } else {
                                        obj10 = c7151qb2.a.a;
                                    }
                                    c0320Db5 = new C0320Db1(str511118, (String) obj10);
                                    c0320Db3 = c0320Db7;
                                    str16 = str27;
                                    c7954tb4 = c7954tb4;
                                    r4 = r6;
                                }
                            }
                            return xu2;
                        }
                        str27 = str22;
                        str15 = str17;
                        str43 = str21;
                        xu2 = xu;
                        c1567Pb1 = c1567Pb1;
                        c0320Db7 = c0320Db3;
                        bool = bool3;
                        r6 = r5;
                        c7151qb2 = (C7151qb1) c7151qb1;
                        C6347nb1 c6347nb111 = c7151qb2.a;
                        String str511119 = c6347nb111.a;
                        list4 = c6347nb111.b;
                        if (1 <= AbstractC6820pM.f(list4)) {
                            obj10 = list4.get(1);
                        } else {
                            obj10 = c7151qb2.a.a;
                        }
                        c0320Db5 = new C0320Db1(str511119, (String) obj10);
                        c0320Db3 = c0320Db7;
                        str16 = str27;
                        c7954tb4 = c7954tb4;
                        r4 = r6;
                    }
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            C9238yN2 c9238yN10 = C9238yN2.a;
                            nu1 = Boolean.valueOf(C9238yN2.y());
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list11112 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set9 = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    c1567Pb1.R = r4;
                    c1567Pb1.S = c7954tb4;
                    c1567Pb1.T = c0320Db3;
                    c1567Pb1.U = str16;
                    c1567Pb1.V = c0320Db5;
                    c1567Pb1.W = null;
                    c1567Pb1.Y = zEquals;
                    c1567Pb1.b0 = 8;
                    if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                        r22 = r4;
                        z5 = zEquals;
                        c7954tb6 = c7954tb4;
                        r9 = r22;
                        c0320Db10 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = UG2.a;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file11 = AbstractC3806e6.a;
                            String str61110 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase11 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb112 = new StringBuilder("SETTINGS set key=");
                            sb112.append(str61110);
                            sb112.append(" ok=");
                            sb112.append(z7);
                            sb112.append(" applies=");
                            AbstractC0094Ax.y(sb112, lowerCase11);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj115 = BG2.a;
                                        Context context12 = r10.a;
                                        C8128uE0 c8128uE10 = EnumC8942xG2.P;
                                        strA = BG2.a(context12);
                                        c8128uE10.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str61111 = c0320Db10.b;
                            String str61112 = c0320Db12.b;
                            List list11113 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61111, " → "), str61112, ". ", str39, strE), true);
                        }
                    }
                    return xu2;
                }
                str14 = " pehle se hi ";
                str15 = str44;
                boolean zB12 = AbstractC2894ag3.b(bool, Boolean.TRUE);
                r8.getClass();
                String strL5 = l(zB12);
                c0320Db4 = new C0320Db1(strL5, strL5);
                str16 = null;
                ?? r312 = r8;
                c0320Db5 = c0320Db4;
                r4 = r312;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN11 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list11114 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set10 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file12 = AbstractC3806e6.a;
                        String str61113 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase12 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb113 = new StringBuilder("SETTINGS set key=");
                        sb113.append(str61113);
                        sb113.append(" ok=");
                        sb113.append(z7);
                        sb113.append(" applies=");
                        AbstractC0094Ax.y(sb113, lowerCase12);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj116 = BG2.a;
                                    Context context13 = r10.a;
                                    C8128uE0 c8128uE11 = EnumC8942xG2.P;
                                    strA = BG2.a(context13);
                                    c8128uE11.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str61114 = c0320Db10.b;
                        String str61115 = c0320Db12.b;
                        List list11115 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61114, " → "), str61115, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 5:
                int i14 = c1567Pb1.X;
                Boolean bool20 = (Boolean) c1567Pb1.V;
                C7954tb1 c7954tb9 = (C7954tb1) c1567Pb1.U;
                String str76 = (String) c1567Pb1.T;
                String str77 = (String) c1567Pb1.S;
                C2191Vb1 c2191Vb4 = (C2191Vb1) c1567Pb1.R;
                Gg3.i(objG4);
                str10 = " hai — kuch nahi badla.";
                obj4 = "on";
                str43 = "voice";
                obj13 = obj13;
                str8 = str76;
                str13 = str77;
                str44 = "needs_input";
                objG2 = objG4;
                obj3 = "voice_engine";
                bool = bool20;
                r8 = c2191Vb4;
                c7954tb4 = c7954tb9;
                str42 = "nothing_to_do";
                i3 = i14;
                c0320Db3 = (C0320Db1) objG2;
                if (c0320Db3 == null) {
                    r8.getClass();
                    return r(str13);
                }
                iC = AbstractC0094Ax.C(c7954tb4.d);
                if (iC != 0) {
                    str14 = " pehle se hi ";
                    if (iC == 1) {
                        if (iC == 2) {
                            throw new C6288nN();
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        strP0 = AbstractC5868ln2.p0(30, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str8).toString(), '\"', '\'')).toString());
                        if (strP0.length() == 0) {
                            jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), c7954tb4.b, " kya rakhna hai?"), false);
                            if (AbstractC8011tn2.o(str44)) {
                                return jSONObjectR3;
                            }
                            jSONObjectR3.put("_reason", str44);
                            return jSONObjectR3;
                        }
                        str18 = str44;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj13)) {
                        }
                        C0320Db1 c0320Db110 = new C0320Db1(strP0, strP0);
                        obj3 = obj3;
                        str45 = "";
                        r4 = r8;
                        c0320Db5 = c0320Db110;
                        c0320Db3 = c0320Db3;
                        obj13 = obj13;
                        str43 = str43;
                        str16 = null;
                        c7954tb4 = c7954tb4;
                        str15 = str18;
                        xu2 = xu2;
                        c1567Pb1 = c1567Pb1;
                        break;
                    } else {
                        str17 = str44;
                        c1567Pb1.R = r8;
                        c1567Pb1.S = str8;
                        c1567Pb1.T = c7954tb4;
                        c1567Pb1.U = bool;
                        c1567Pb1.V = c0320Db3;
                        c1567Pb1.X = i3;
                        c1567Pb1.b0 = 6;
                        listM = r8.m(c7954tb4);
                        if (listM == xu2) {
                            return xu2;
                        }
                        i5 = i3;
                        ?? r313 = r8;
                        obj6 = listM;
                        r5 = r313;
                        list = (List) obj6;
                        if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                            str45 = "";
                            zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                            list3 = AbstractC0216Cb1.k;
                            if (zB2) {
                                abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                            } else {
                                abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                            }
                        } else {
                            str45 = "";
                            abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                        }
                        str19 = c7954tb4.a;
                        str20 = str43;
                        if (AbstractC2894ag3.b(str19, str20)) {
                            str21 = str20;
                            if (!(abstractC7686sb1K instanceof C7151qb1)) {
                                Map map6 = AbstractC6392nk2.a;
                                if (str8 == null) {
                                    str30 = str45;
                                } else {
                                    str30 = str8;
                                }
                                strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                                length = strD.length();
                                abstractC7686sb1K = abstractC7686sb1K;
                                c0112Bb1 = C0112Bb1.b;
                                obj13 = obj13;
                                c0112Bb2 = C0112Bb1.c;
                                if (length == 0) {
                                    str19 = str19;
                                    c9562zb1 = c0112Bb1;
                                    c1567Pb1 = c1567Pb1;
                                    bool3 = bool;
                                    xu = xu2;
                                } else {
                                    str19 = str19;
                                    xu = xu2;
                                    bool3 = bool;
                                    setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                                    z2 = setT0 instanceof Collection;
                                    if (z2) {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it = setT0.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                c1567Pb1 = c1567Pb1;
                                                if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                                    c9562zb1 = new C9562zb1(false);
                                                } else {
                                                    c1567Pb1 = c1567Pb1;
                                                    it = it2;
                                                }
                                            } else {
                                                c1567Pb1 = c1567Pb1;
                                                if (z2) {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it3 = setT0.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            it4 = it3;
                                                            if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                                c9562zb1 = new C9562zb1(true);
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                            if (c0008Ab1M != null) {
                                                                c9562zb1 = c0008Ab1M;
                                                            } else {
                                                                if (z2) {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it5 = setT0.iterator();
                                                                    while (true) {
                                                                        if (!it5.hasNext()) {
                                                                            list2 = AbstractC0216Cb1.o;
                                                                            if (list2 instanceof Collection) {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                it6 = list2.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            c9562zb1 = c0112Bb2;
                                                                        } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                c9562zb1 = c0112Bb1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                List list11116 = AbstractC4640hC1.a;
                                boolean zB13 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                                z3 = c9562zb1 instanceof C9562zb1;
                                if (!z3) {
                                }
                                if (c9562zb1 instanceof C0008Ab1) {
                                    List list11117 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                                    if (c6347nb1H == null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (z3) {
                                    c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                                    if (c0008Ab1M2 != null) {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    } else {
                                        c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                    }
                                } else if (c9562zb1.equals(c0112Bb1)) {
                                    List list11118 = AbstractC0216Cb1.a;
                                    c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                                } else {
                                    if (!c9562zb1.equals(c0112Bb2)) {
                                        throw new C6288nN();
                                    }
                                    c6347nb1H = null;
                                }
                                break;
                            }
                            if (c6347nb1H != null) {
                                if (str8 == null) {
                                    str22 = str45;
                                } else {
                                    str22 = str8;
                                }
                                if (AbstractC8011tn2.o(str22)) {
                                    str22 = "next";
                                }
                            } else {
                                str22 = null;
                            }
                            if (c6347nb1H != null) {
                                c7151qb1 = new C7151qb1(c6347nb1H);
                            } else {
                                c7151qb1 = abstractC7686sb1K;
                            }
                            if (c7151qb1 instanceof C7151qb1) {
                                str23 = str17;
                                c0320Db6 = c0320Db3;
                                str24 = str21;
                                if (c7151qb1 instanceof C7418rb1) {
                                    if (str8 == null) {
                                        str26 = str45;
                                    } else {
                                        str26 = str8;
                                    }
                                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                    if (AbstractC8011tn2.o("ambiguous")) {
                                        return jSONObjectR5;
                                    }
                                    jSONObjectR5.put("_reason", "ambiguous");
                                    return jSONObjectR5;
                                }
                                if (c7151qb1.equals(C6883pb1.a)) {
                                    throw new C6288nN();
                                }
                                if (str8 == null) {
                                    str8 = str45;
                                }
                                String strQ12 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                                String str5111110 = c0320Db6.b;
                                if (AbstractC2894ag3.b(str19, str24)) {
                                    str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                                } else {
                                    str25 = str45;
                                }
                                StringBuilder sb114 = new StringBuilder();
                                AbstractC0707Gu0.p(sb114, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                                AbstractC0707Gu0.p(sb114, strQ12, ". (Abhi: ", str5111110, ")");
                                sb114.append(str25);
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb114.toString(), false);
                                if (AbstractC8011tn2.o(str23)) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", str23);
                                return jSONObjectR4;
                            }
                            if (c7954tb4.e instanceof C4741hb1) {
                                c6347nb1 = ((C7151qb1) c7151qb1).a;
                                if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                    c1567Pb1 = c1567Pb1;
                                    if (i5 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1567Pb1.R = r5;
                                    c1567Pb1.S = c7954tb4;
                                    Boolean bool110 = bool3;
                                    c1567Pb1.T = bool110;
                                    c1567Pb1.U = c0320Db3;
                                    c1567Pb1.V = str22;
                                    c1567Pb1.W = c7151qb1;
                                    c1567Pb1.b0 = 7;
                                    String str5111111 = c6347nb1.a;
                                    str15 = str17;
                                    str28 = str22;
                                    str43 = str21;
                                    bool4 = bool110;
                                    c0320Db8 = c0320Db3;
                                    objK2 = r5.k(c7954tb4, null, z, str5111111, c1567Pb1);
                                    xu2 = xu;
                                    if (objK2 != xu2) {
                                        c7954tb5 = c7954tb4;
                                        abstractC7686sb1 = c7151qb1;
                                        str29 = str28;
                                        r7 = r5;
                                        jSONObject2 = (JSONObject) objK2;
                                        if (jSONObject2 != null) {
                                            return jSONObject2;
                                        }
                                        c0320Db7 = c0320Db8;
                                        bool = bool4;
                                        String str5111112 = str29;
                                        c7151qb1 = abstractC7686sb1;
                                        c7954tb4 = c7954tb5;
                                        str27 = str5111112;
                                        r6 = r7;
                                        c7151qb2 = (C7151qb1) c7151qb1;
                                        C6347nb1 c6347nb112 = c7151qb2.a;
                                        String str5111113 = c6347nb112.a;
                                        list4 = c6347nb112.b;
                                        if (1 <= AbstractC6820pM.f(list4)) {
                                            obj10 = list4.get(1);
                                        } else {
                                            obj10 = c7151qb2.a.a;
                                        }
                                        c0320Db5 = new C0320Db1(str5111113, (String) obj10);
                                        c0320Db3 = c0320Db7;
                                        str16 = str27;
                                        c7954tb4 = c7954tb4;
                                        r4 = r6;
                                    }
                                }
                                return xu2;
                            }
                            str27 = str22;
                            str15 = str17;
                            str43 = str21;
                            xu2 = xu;
                            c1567Pb1 = c1567Pb1;
                            c0320Db7 = c0320Db3;
                            bool = bool3;
                            r6 = r5;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb113 = c7151qb2.a;
                            String str5111114 = c6347nb113.a;
                            list4 = c6347nb113.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str5111114, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                        } else {
                            str21 = str20;
                        }
                        bool3 = bool;
                        xu = xu2;
                        obj13 = obj13;
                        c6347nb1H = null;
                        if (c6347nb1H != null) {
                            if (str8 == null) {
                                str22 = str45;
                            } else {
                                str22 = str8;
                            }
                            if (AbstractC8011tn2.o(str22)) {
                                str22 = "next";
                            }
                        } else {
                            str22 = null;
                        }
                        if (c6347nb1H != null) {
                            c7151qb1 = new C7151qb1(c6347nb1H);
                        } else {
                            c7151qb1 = abstractC7686sb1K;
                        }
                        if (c7151qb1 instanceof C7151qb1) {
                            str23 = str17;
                            c0320Db6 = c0320Db3;
                            str24 = str21;
                            if (c7151qb1 instanceof C7418rb1) {
                                if (str8 == null) {
                                    str26 = str45;
                                } else {
                                    str26 = str8;
                                }
                                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                                if (AbstractC8011tn2.o("ambiguous")) {
                                    return jSONObjectR5;
                                }
                                jSONObjectR5.put("_reason", "ambiguous");
                                return jSONObjectR5;
                            }
                            if (c7151qb1.equals(C6883pb1.a)) {
                                throw new C6288nN();
                            }
                            if (str8 == null) {
                                str8 = str45;
                            }
                            String strQ13 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                            String str5111115 = c0320Db6.b;
                            if (AbstractC2894ag3.b(str19, str24)) {
                                str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                            } else {
                                str25 = str45;
                            }
                            StringBuilder sb115 = new StringBuilder();
                            AbstractC0707Gu0.p(sb115, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                            AbstractC0707Gu0.p(sb115, strQ13, ". (Abhi: ", str5111115, ")");
                            sb115.append(str25);
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb115.toString(), false);
                            if (AbstractC8011tn2.o(str23)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", str23);
                            return jSONObjectR4;
                        }
                        if (c7954tb4.e instanceof C4741hb1) {
                            c6347nb1 = ((C7151qb1) c7151qb1).a;
                            if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                                c1567Pb1 = c1567Pb1;
                                if (i5 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1567Pb1.R = r5;
                                c1567Pb1.S = c7954tb4;
                                Boolean bool111 = bool3;
                                c1567Pb1.T = bool111;
                                c1567Pb1.U = c0320Db3;
                                c1567Pb1.V = str22;
                                c1567Pb1.W = c7151qb1;
                                c1567Pb1.b0 = 7;
                                String str5111116 = c6347nb1.a;
                                str15 = str17;
                                str28 = str22;
                                str43 = str21;
                                bool4 = bool111;
                                c0320Db8 = c0320Db3;
                                objK2 = r5.k(c7954tb4, null, z, str5111116, c1567Pb1);
                                xu2 = xu;
                                if (objK2 != xu2) {
                                    c7954tb5 = c7954tb4;
                                    abstractC7686sb1 = c7151qb1;
                                    str29 = str28;
                                    r7 = r5;
                                    jSONObject2 = (JSONObject) objK2;
                                    if (jSONObject2 != null) {
                                        return jSONObject2;
                                    }
                                    c0320Db7 = c0320Db8;
                                    bool = bool4;
                                    String str5111117 = str29;
                                    c7151qb1 = abstractC7686sb1;
                                    c7954tb4 = c7954tb5;
                                    str27 = str5111117;
                                    r6 = r7;
                                    c7151qb2 = (C7151qb1) c7151qb1;
                                    C6347nb1 c6347nb114 = c7151qb2.a;
                                    String str5111118 = c6347nb114.a;
                                    list4 = c6347nb114.b;
                                    if (1 <= AbstractC6820pM.f(list4)) {
                                        obj10 = list4.get(1);
                                    } else {
                                        obj10 = c7151qb2.a.a;
                                    }
                                    c0320Db5 = new C0320Db1(str5111118, (String) obj10);
                                    c0320Db3 = c0320Db7;
                                    str16 = str27;
                                    c7954tb4 = c7954tb4;
                                    r4 = r6;
                                }
                            }
                            return xu2;
                        }
                        str27 = str22;
                        str15 = str17;
                        str43 = str21;
                        xu2 = xu;
                        c1567Pb1 = c1567Pb1;
                        c0320Db7 = c0320Db3;
                        bool = bool3;
                        r6 = r5;
                        c7151qb2 = (C7151qb1) c7151qb1;
                        C6347nb1 c6347nb115 = c7151qb2.a;
                        String str5111119 = c6347nb115.a;
                        list4 = c6347nb115.b;
                        if (1 <= AbstractC6820pM.f(list4)) {
                            obj10 = list4.get(1);
                        } else {
                            obj10 = c7151qb2.a.a;
                        }
                        c0320Db5 = new C0320Db1(str5111119, (String) obj10);
                        c0320Db3 = c0320Db7;
                        str16 = str27;
                        c7954tb4 = c7954tb4;
                        r4 = r6;
                    }
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            C9238yN2 c9238yN12 = C9238yN2.a;
                            nu1 = Boolean.valueOf(C9238yN2.y());
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list11119 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set11 = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    c1567Pb1.R = r4;
                    c1567Pb1.S = c7954tb4;
                    c1567Pb1.T = c0320Db3;
                    c1567Pb1.U = str16;
                    c1567Pb1.V = c0320Db5;
                    c1567Pb1.W = null;
                    c1567Pb1.Y = zEquals;
                    c1567Pb1.b0 = 8;
                    if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                        r22 = r4;
                        z5 = zEquals;
                        c7954tb6 = c7954tb4;
                        r9 = r22;
                        c0320Db10 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = UG2.a;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file13 = AbstractC3806e6.a;
                            String str61116 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase13 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb116 = new StringBuilder("SETTINGS set key=");
                            sb116.append(str61116);
                            sb116.append(" ok=");
                            sb116.append(z7);
                            sb116.append(" applies=");
                            AbstractC0094Ax.y(sb116, lowerCase13);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj117 = BG2.a;
                                        Context context14 = r10.a;
                                        C8128uE0 c8128uE12 = EnumC8942xG2.P;
                                        strA = BG2.a(context14);
                                        c8128uE12.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str61117 = c0320Db10.b;
                            String str61118 = c0320Db12.b;
                            List list111110 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61117, " → "), str61118, ". ", str39, strE), true);
                        }
                    }
                    return xu2;
                }
                str14 = " pehle se hi ";
                str15 = str44;
                boolean zB14 = AbstractC2894ag3.b(bool, Boolean.TRUE);
                r8.getClass();
                String strL6 = l(zB14);
                c0320Db4 = new C0320Db1(strL6, strL6);
                str16 = null;
                ?? r314 = r8;
                c0320Db5 = c0320Db4;
                r4 = r314;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN13 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list111111 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set12 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file14 = AbstractC3806e6.a;
                        String str61119 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase14 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb117 = new StringBuilder("SETTINGS set key=");
                        sb117.append(str61119);
                        sb117.append(" ok=");
                        sb117.append(z7);
                        sb117.append(" applies=");
                        AbstractC0094Ax.y(sb117, lowerCase14);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj118 = BG2.a;
                                    Context context15 = r10.a;
                                    C8128uE0 c8128uE13 = EnumC8942xG2.P;
                                    strA = BG2.a(context15);
                                    c8128uE13.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str611110 = c0320Db10.b;
                        String str611111 = c0320Db12.b;
                        List list111112 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str611110, " → "), str611111, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 6:
                int i15 = c1567Pb1.X;
                C0320Db1 c0320Db20 = (C0320Db1) c1567Pb1.V;
                i5 = i15;
                Boolean bool21 = (Boolean) c1567Pb1.U;
                C7954tb1 c7954tb10 = (C7954tb1) c1567Pb1.T;
                String str78 = (String) c1567Pb1.S;
                C2191Vb1 c2191Vb5 = (C2191Vb1) c1567Pb1.R;
                Gg3.i(objG4);
                str10 = " hai — kuch nahi badla.";
                str17 = "needs_input";
                obj4 = "on";
                str43 = "voice";
                obj13 = obj13;
                str8 = str78;
                str14 = " pehle se hi ";
                c0320Db3 = c0320Db20;
                r5 = c2191Vb5;
                obj6 = objG4;
                obj3 = "voice_engine";
                bool = bool21;
                c7954tb4 = c7954tb10;
                str42 = "nothing_to_do";
                list = (List) obj6;
                if (AbstractC2894ag3.b(c7954tb4.a, obj3)) {
                    str45 = "";
                    zB2 = AbstractC2894ag3.b(AbstractC0216Cb1.j(str8), Boolean.FALSE);
                    list3 = AbstractC0216Cb1.k;
                    if (zB2) {
                        abstractC7686sb1K = new C7151qb1((C6347nb1) list3.get(0));
                    } else {
                        abstractC7686sb1K = AbstractC0216Cb1.k(str8, list3);
                    }
                } else {
                    str45 = "";
                    abstractC7686sb1K = AbstractC0216Cb1.k(str8, list);
                }
                str19 = c7954tb4.a;
                str20 = str43;
                if (AbstractC2894ag3.b(str19, str20)) {
                    str21 = str20;
                    if (!(abstractC7686sb1K instanceof C7151qb1)) {
                        Map map7 = AbstractC6392nk2.a;
                        if (str8 == null) {
                            str30 = str45;
                        } else {
                            str30 = str8;
                        }
                        strD = AbstractC0216Cb1.d(AbstractC6392nk2.i(str30));
                        length = strD.length();
                        abstractC7686sb1K = abstractC7686sb1K;
                        c0112Bb1 = C0112Bb1.b;
                        obj13 = obj13;
                        c0112Bb2 = C0112Bb1.c;
                        if (length == 0) {
                            str19 = str19;
                            c9562zb1 = c0112Bb1;
                            c1567Pb1 = c1567Pb1;
                            bool3 = bool;
                            xu = xu2;
                        } else {
                            str19 = str19;
                            xu = xu2;
                            bool3 = bool;
                            setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
                            z2 = setT0 instanceof Collection;
                            if (z2) {
                                it = setT0.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        it2 = it;
                                        c1567Pb1 = c1567Pb1;
                                        if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                            c9562zb1 = new C9562zb1(false);
                                        } else {
                                            c1567Pb1 = c1567Pb1;
                                            it = it2;
                                        }
                                    } else {
                                        c1567Pb1 = c1567Pb1;
                                        if (z2) {
                                            it3 = setT0.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    it4 = it3;
                                                    if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                        c9562zb1 = new C9562zb1(true);
                                                    } else {
                                                        it3 = it4;
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = setT0.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    it4 = it3;
                                                    if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                        c9562zb1 = new C9562zb1(true);
                                                    } else {
                                                        it3 = it4;
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                it = setT0.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        it2 = it;
                                        c1567Pb1 = c1567Pb1;
                                        if (AbstractC0216Cb1.l.contains((String) it.next())) {
                                            c9562zb1 = new C9562zb1(false);
                                        } else {
                                            c1567Pb1 = c1567Pb1;
                                            it = it2;
                                        }
                                    } else {
                                        c1567Pb1 = c1567Pb1;
                                        if (z2) {
                                            it3 = setT0.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    it4 = it3;
                                                    if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                        c9562zb1 = new C9562zb1(true);
                                                    } else {
                                                        it3 = it4;
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = setT0.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    it4 = it3;
                                                    if (AbstractC0216Cb1.m.contains((String) it3.next())) {
                                                        c9562zb1 = new C9562zb1(true);
                                                    } else {
                                                        it3 = it4;
                                                    }
                                                } else {
                                                    c0008Ab1M = AbstractC0216Cb1.m(str8);
                                                    if (c0008Ab1M != null) {
                                                        c9562zb1 = c0008Ab1M;
                                                    } else {
                                                        if (z2) {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        } else {
                                                            it5 = setT0.iterator();
                                                            while (true) {
                                                                if (!it5.hasNext()) {
                                                                    list2 = AbstractC0216Cb1.o;
                                                                    if (list2 instanceof Collection) {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it6 = list2.iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                if (AbstractC0216Cb1.g(strD, (String) it6.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c9562zb1 = c0112Bb2;
                                                                } else if (AbstractC0216Cb1.n.contains((String) it5.next())) {
                                                                }
                                                            }
                                                        }
                                                        c9562zb1 = c0112Bb1;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        List list111113 = AbstractC4640hC1.a;
                        boolean zB15 = AbstractC4640hC1.b((EnumC4104fC1) r5.b.a());
                        z3 = c9562zb1 instanceof C9562zb1;
                        if (!z3) {
                        }
                        if (c9562zb1 instanceof C0008Ab1) {
                            List list111114 = AbstractC0216Cb1.a;
                            c6347nb1H = AbstractC0216Cb1.i(c0320Db3.a, list, ((C0008Ab1) c9562zb1).b);
                            if (c6347nb1H == null) {
                                c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                            }
                        } else if (z3) {
                            c0008Ab1M2 = AbstractC0216Cb1.m(str8);
                            if (c0008Ab1M2 != null) {
                                c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                            } else {
                                c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                            }
                        } else if (c9562zb1.equals(c0112Bb1)) {
                            List list111115 = AbstractC0216Cb1.a;
                            c6347nb1H = AbstractC0216Cb1.h(c0320Db3.a, list);
                        } else {
                            if (!c9562zb1.equals(c0112Bb2)) {
                                throw new C6288nN();
                            }
                            c6347nb1H = null;
                        }
                        break;
                    }
                    if (c6347nb1H != null) {
                        if (str8 == null) {
                            str22 = str45;
                        } else {
                            str22 = str8;
                        }
                        if (AbstractC8011tn2.o(str22)) {
                            str22 = "next";
                        }
                    } else {
                        str22 = null;
                    }
                    if (c6347nb1H != null) {
                        c7151qb1 = new C7151qb1(c6347nb1H);
                    } else {
                        c7151qb1 = abstractC7686sb1K;
                    }
                    if (c7151qb1 instanceof C7151qb1) {
                        str23 = str17;
                        c0320Db6 = c0320Db3;
                        str24 = str21;
                        if (c7151qb1 instanceof C7418rb1) {
                            if (str8 == null) {
                                str26 = str45;
                            } else {
                                str26 = str8;
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                            if (AbstractC8011tn2.o("ambiguous")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put("_reason", "ambiguous");
                            return jSONObjectR5;
                        }
                        if (c7151qb1.equals(C6883pb1.a)) {
                            throw new C6288nN();
                        }
                        if (str8 == null) {
                            str8 = str45;
                        }
                        String strQ14 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                        String str51111110 = c0320Db6.b;
                        if (AbstractC2894ag3.b(str19, str24)) {
                            str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                        } else {
                            str25 = str45;
                        }
                        StringBuilder sb118 = new StringBuilder();
                        AbstractC0707Gu0.p(sb118, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                        AbstractC0707Gu0.p(sb118, strQ14, ". (Abhi: ", str51111110, ")");
                        sb118.append(str25);
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb118.toString(), false);
                        if (AbstractC8011tn2.o(str23)) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", str23);
                        return jSONObjectR4;
                    }
                    if (c7954tb4.e instanceof C4741hb1) {
                        c6347nb1 = ((C7151qb1) c7151qb1).a;
                        if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                            c1567Pb1 = c1567Pb1;
                            if (i5 != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1567Pb1.R = r5;
                            c1567Pb1.S = c7954tb4;
                            Boolean bool112 = bool3;
                            c1567Pb1.T = bool112;
                            c1567Pb1.U = c0320Db3;
                            c1567Pb1.V = str22;
                            c1567Pb1.W = c7151qb1;
                            c1567Pb1.b0 = 7;
                            String str51111111 = c6347nb1.a;
                            str15 = str17;
                            str28 = str22;
                            str43 = str21;
                            bool4 = bool112;
                            c0320Db8 = c0320Db3;
                            objK2 = r5.k(c7954tb4, null, z, str51111111, c1567Pb1);
                            xu2 = xu;
                            if (objK2 != xu2) {
                                c7954tb5 = c7954tb4;
                                abstractC7686sb1 = c7151qb1;
                                str29 = str28;
                                r7 = r5;
                                jSONObject2 = (JSONObject) objK2;
                                if (jSONObject2 != null) {
                                    return jSONObject2;
                                }
                                c0320Db7 = c0320Db8;
                                bool = bool4;
                                String str51111112 = str29;
                                c7151qb1 = abstractC7686sb1;
                                c7954tb4 = c7954tb5;
                                str27 = str51111112;
                                r6 = r7;
                                c7151qb2 = (C7151qb1) c7151qb1;
                                C6347nb1 c6347nb116 = c7151qb2.a;
                                String str51111113 = c6347nb116.a;
                                list4 = c6347nb116.b;
                                if (1 <= AbstractC6820pM.f(list4)) {
                                    obj10 = list4.get(1);
                                } else {
                                    obj10 = c7151qb2.a.a;
                                }
                                c0320Db5 = new C0320Db1(str51111113, (String) obj10);
                                c0320Db3 = c0320Db7;
                                str16 = str27;
                                c7954tb4 = c7954tb4;
                                r4 = r6;
                                str31 = c0320Db3.a;
                                str32 = c0320Db5.a;
                                if (AbstractC2894ag3.b(str32, str31)) {
                                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                                    if (AbstractC8011tn2.o(str42)) {
                                        return jSONObjectR8;
                                    }
                                    jSONObjectR8.put("_reason", str42);
                                    return jSONObjectR8;
                                }
                                obj7 = "voice_guardian";
                                str33 = str43;
                                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                                    obj4 = obj4;
                                    if (AbstractC2894ag3.b(str32, obj4)) {
                                        C9238yN2 c9238yN14 = C9238yN2.a;
                                        nu1 = Boolean.valueOf(C9238yN2.y());
                                        bool5 = Boolean.FALSE;
                                        z6 = nu1 instanceof NU1;
                                        obj9 = nu1;
                                        if (z6) {
                                            obj9 = bool5;
                                        }
                                        if (!((Boolean) obj9).booleanValue()) {
                                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                            if (AbstractC8011tn2.o(str15)) {
                                                return jSONObjectR7;
                                            }
                                            jSONObjectR7.put("_reason", str15);
                                            return jSONObjectR7;
                                        }
                                    } else {
                                        obj4 = obj4;
                                    }
                                }
                                List list111116 = AbstractC0216Cb1.a;
                                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                                context = r4.a;
                                if (zEquals) {
                                    Ke3.d(context, "keep_guardian_monitor", true);
                                }
                                obj8 = obj13;
                                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                                    Set set13 = CC2.a;
                                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                                            return jSONObjectR6;
                                        }
                                        jSONObjectR6.put("_reason", "blocked_by_policy");
                                        return jSONObjectR6;
                                    }
                                }
                                c1567Pb1.R = r4;
                                c1567Pb1.S = c7954tb4;
                                c1567Pb1.T = c0320Db3;
                                c1567Pb1.U = str16;
                                c1567Pb1.V = c0320Db5;
                                c1567Pb1.W = null;
                                c1567Pb1.Y = zEquals;
                                c1567Pb1.b0 = 8;
                                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                                    r22 = r4;
                                    z5 = zEquals;
                                    c7954tb6 = c7954tb4;
                                    r9 = r22;
                                    c0320Db10 = c0320Db3;
                                    str34 = str16;
                                    c0320Db9 = c0320Db5;
                                    nu2 = UG2.a;
                                    c1567Pb1.R = r9;
                                    c1567Pb1.S = c7954tb6;
                                    c1567Pb1.T = c0320Db10;
                                    c1567Pb1.U = str34;
                                    c1567Pb1.V = c0320Db9;
                                    c1567Pb1.W = nu2;
                                    c1567Pb1.Y = z5;
                                    c1567Pb1.b0 = 9;
                                    objG3 = r9.g(c7954tb6, c1567Pb1);
                                    if (objG3 != xu2) {
                                        c0320Db11 = c0320Db9;
                                        c7954tb7 = c7954tb6;
                                        objG4 = objG3;
                                        r9 = r9;
                                        nu3 = (C0320Db1) objG4;
                                        r10 = r9;
                                        obj11 = nu3;
                                        if (obj11 instanceof NU1) {
                                            obj11 = null;
                                        }
                                        c0320Db12 = (C0320Db1) obj11;
                                        if (!(nu2 instanceof NU1)) {
                                            z7 = false;
                                        } else {
                                            if (c0320Db12 != null) {
                                                str41 = c0320Db12.a;
                                            } else {
                                                str41 = null;
                                            }
                                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                        }
                                        File file15 = AbstractC3806e6.a;
                                        String str611112 = c7954tb7.a;
                                        i6 = c7954tb7.f;
                                        if (i6 == 1) {
                                            str35 = "NOW";
                                        } else if (i6 == 2) {
                                            str35 = "NEXT_SESSION";
                                        } else {
                                            if (i6 != 3) {
                                                throw null;
                                            }
                                            str35 = "NEXT_BOOT";
                                        }
                                        String lowerCase15 = str35.toLowerCase(Locale.ROOT);
                                        z8 = z5;
                                        StringBuilder sb119 = new StringBuilder("SETTINGS set key=");
                                        sb119.append(str611112);
                                        sb119.append(" ok=");
                                        sb119.append(z7);
                                        sb119.append(" applies=");
                                        AbstractC0094Ax.y(sb119, lowerCase15);
                                        str36 = c7954tb7.b;
                                        if (!z7) {
                                            if (c0320Db12 != null) {
                                                str40 = c0320Db10.b;
                                            } else {
                                                str40 = c0320Db10.b;
                                            }
                                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                            if (AbstractC8011tn2.o("error")) {
                                                return jSONObjectR9;
                                            }
                                            jSONObjectR9.put("_reason", "error");
                                            return jSONObjectR9;
                                        }
                                        str37 = c7954tb7.a;
                                        switch (str37.hashCode()) {
                                            case -2076339863:
                                                if (!str37.equals("battery_saver_wake_word")) {
                                                }
                                                break;
                                            case -1613589672:
                                                if (str37.equals("language")) {
                                                    strE = str45;
                                                } else {
                                                    Object obj119 = BG2.a;
                                                    Context context16 = r10.a;
                                                    C8128uE0 c8128uE14 = EnumC8942xG2.P;
                                                    strA = BG2.a(context16);
                                                    c8128uE14.getClass();
                                                    if (C8128uE0.f(strA) == null) {
                                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                                    } else {
                                                        strE = str45;
                                                    }
                                                }
                                                break;
                                            case -1186110119:
                                                if (!str37.equals("auto_update")) {
                                                }
                                                break;
                                            case -870907421:
                                                if (!str37.equals("battery_saver")) {
                                                }
                                                break;
                                            case -209667601:
                                                if (str37.equals(obj3)) {
                                                    strE = str45;
                                                } else {
                                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                                }
                                                break;
                                            case -163871951:
                                                if (str37.equals("recording_mode")) {
                                                    strE = str45;
                                                } else {
                                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                                }
                                                break;
                                            case 112386354:
                                                if (str37.equals(str33)) {
                                                    strE = str45;
                                                } else {
                                                    if (str34 != null) {
                                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                                    } else {
                                                        strH = str45;
                                                    }
                                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                                    bool6 = Boolean.FALSE;
                                                    z9 = nu4 instanceof NU1;
                                                    obj12 = nu4;
                                                    if (z9) {
                                                        obj12 = bool6;
                                                    }
                                                    if (((Boolean) obj12).booleanValue()) {
                                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                                    } else {
                                                        str38 = str45;
                                                    }
                                                    strE = AbstractC3708dj.j(strH, str38);
                                                }
                                                break;
                                            case 253745996:
                                                if (str37.equals(obj8)) {
                                                    strE = str45;
                                                } else {
                                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                                }
                                                break;
                                            case 757362655:
                                                if (str37.equals("conversation_mode")) {
                                                    strE = str45;
                                                } else {
                                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                                }
                                                break;
                                            case 1317356030:
                                                if (str37.equals(obj7)) {
                                                    strE = str45;
                                                } else {
                                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                                }
                                                break;
                                            default:
                                                strE = str45;
                                                break;
                                        }
                                        String str611113 = c0320Db10.b;
                                        String str611114 = c0320Db12.b;
                                        List list111117 = AbstractC0216Cb1.a;
                                        iC2 = AbstractC0094Ax.C(i6);
                                        if (iC2 == 0) {
                                            str39 = "Abhi se lagu.";
                                        } else if (iC2 == 1) {
                                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                                        } else {
                                            if (iC2 != 2) {
                                                throw new C6288nN();
                                            }
                                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                                        }
                                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str611113, " → "), str611114, ". ", str39, strE), true);
                                    }
                                }
                            }
                        }
                        return xu2;
                    }
                    str27 = str22;
                    str15 = str17;
                    str43 = str21;
                    xu2 = xu;
                    c1567Pb1 = c1567Pb1;
                    c0320Db7 = c0320Db3;
                    bool = bool3;
                    r6 = r5;
                    c7151qb2 = (C7151qb1) c7151qb1;
                    C6347nb1 c6347nb117 = c7151qb2.a;
                    String str51111114 = c6347nb117.a;
                    list4 = c6347nb117.b;
                    if (1 <= AbstractC6820pM.f(list4)) {
                        obj10 = list4.get(1);
                    } else {
                        obj10 = c7151qb2.a.a;
                    }
                    c0320Db5 = new C0320Db1(str51111114, (String) obj10);
                    c0320Db3 = c0320Db7;
                    str16 = str27;
                    c7954tb4 = c7954tb4;
                    r4 = r6;
                    str31 = c0320Db3.a;
                    str32 = c0320Db5.a;
                    if (AbstractC2894ag3.b(str32, str31)) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                        if (AbstractC8011tn2.o(str42)) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", str42);
                        return jSONObjectR8;
                    }
                    obj7 = "voice_guardian";
                    str33 = str43;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                        obj4 = obj4;
                        if (AbstractC2894ag3.b(str32, obj4)) {
                            C9238yN2 c9238yN15 = C9238yN2.a;
                            nu1 = Boolean.valueOf(C9238yN2.y());
                            bool5 = Boolean.FALSE;
                            z6 = nu1 instanceof NU1;
                            obj9 = nu1;
                            if (z6) {
                                obj9 = bool5;
                            }
                            if (!((Boolean) obj9).booleanValue()) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                if (AbstractC8011tn2.o(str15)) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", str15);
                                return jSONObjectR7;
                            }
                        } else {
                            obj4 = obj4;
                        }
                    }
                    List list111118 = AbstractC0216Cb1.a;
                    zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                    context = r4.a;
                    if (zEquals) {
                        Ke3.d(context, "keep_guardian_monitor", true);
                    }
                    obj8 = obj13;
                    if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                        gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                        Set set14 = CC2.a;
                        if (!CC2.a(gb2, EnumC3872eL1.P)) {
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "blocked_by_policy");
                            return jSONObjectR6;
                        }
                    }
                    c1567Pb1.R = r4;
                    c1567Pb1.S = c7954tb4;
                    c1567Pb1.T = c0320Db3;
                    c1567Pb1.U = str16;
                    c1567Pb1.V = c0320Db5;
                    c1567Pb1.W = null;
                    c1567Pb1.Y = zEquals;
                    c1567Pb1.b0 = 8;
                    if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                        r22 = r4;
                        z5 = zEquals;
                        c7954tb6 = c7954tb4;
                        r9 = r22;
                        c0320Db10 = c0320Db3;
                        str34 = str16;
                        c0320Db9 = c0320Db5;
                        nu2 = UG2.a;
                        c1567Pb1.R = r9;
                        c1567Pb1.S = c7954tb6;
                        c1567Pb1.T = c0320Db10;
                        c1567Pb1.U = str34;
                        c1567Pb1.V = c0320Db9;
                        c1567Pb1.W = nu2;
                        c1567Pb1.Y = z5;
                        c1567Pb1.b0 = 9;
                        objG3 = r9.g(c7954tb6, c1567Pb1);
                        if (objG3 != xu2) {
                            c0320Db11 = c0320Db9;
                            c7954tb7 = c7954tb6;
                            objG4 = objG3;
                            r9 = r9;
                            nu3 = (C0320Db1) objG4;
                            r10 = r9;
                            obj11 = nu3;
                            if (obj11 instanceof NU1) {
                                obj11 = null;
                            }
                            c0320Db12 = (C0320Db1) obj11;
                            if (!(nu2 instanceof NU1)) {
                                z7 = false;
                            } else {
                                if (c0320Db12 != null) {
                                    str41 = c0320Db12.a;
                                } else {
                                    str41 = null;
                                }
                                if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                            File file16 = AbstractC3806e6.a;
                            String str611115 = c7954tb7.a;
                            i6 = c7954tb7.f;
                            if (i6 == 1) {
                                str35 = "NOW";
                            } else if (i6 == 2) {
                                str35 = "NEXT_SESSION";
                            } else {
                                if (i6 != 3) {
                                    throw null;
                                }
                                str35 = "NEXT_BOOT";
                            }
                            String lowerCase16 = str35.toLowerCase(Locale.ROOT);
                            z8 = z5;
                            StringBuilder sb1110 = new StringBuilder("SETTINGS set key=");
                            sb1110.append(str611115);
                            sb1110.append(" ok=");
                            sb1110.append(z7);
                            sb1110.append(" applies=");
                            AbstractC0094Ax.y(sb1110, lowerCase16);
                            str36 = c7954tb7.b;
                            if (!z7) {
                                if (c0320Db12 != null) {
                                    str40 = c0320Db10.b;
                                } else {
                                    str40 = c0320Db10.b;
                                }
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "error");
                                return jSONObjectR9;
                            }
                            str37 = c7954tb7.a;
                            switch (str37.hashCode()) {
                                case -2076339863:
                                    if (!str37.equals("battery_saver_wake_word")) {
                                    }
                                    break;
                                case -1613589672:
                                    if (str37.equals("language")) {
                                        strE = str45;
                                    } else {
                                        Object obj1110 = BG2.a;
                                        Context context17 = r10.a;
                                        C8128uE0 c8128uE15 = EnumC8942xG2.P;
                                        strA = BG2.a(context17);
                                        c8128uE15.getClass();
                                        if (C8128uE0.f(strA) == null) {
                                            strE = " App ki screens bhi isi bhasha me ho gayi.";
                                        } else {
                                            strE = str45;
                                        }
                                    }
                                    break;
                                case -1186110119:
                                    if (!str37.equals("auto_update")) {
                                    }
                                    break;
                                case -870907421:
                                    if (!str37.equals("battery_saver")) {
                                    }
                                    break;
                                case -209667601:
                                    if (str37.equals(obj3)) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case -163871951:
                                    if (str37.equals("recording_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                    }
                                    break;
                                case 112386354:
                                    if (str37.equals(str33)) {
                                        strE = str45;
                                    } else {
                                        if (str34 != null) {
                                            strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                        } else {
                                            strH = str45;
                                        }
                                        nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                        bool6 = Boolean.FALSE;
                                        z9 = nu4 instanceof NU1;
                                        obj12 = nu4;
                                        if (z9) {
                                            obj12 = bool6;
                                        }
                                        if (((Boolean) obj12).booleanValue()) {
                                            str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                        } else {
                                            str38 = str45;
                                        }
                                        strE = AbstractC3708dj.j(strH, str38);
                                    }
                                    break;
                                case 253745996:
                                    if (str37.equals(obj8)) {
                                        strE = str45;
                                    } else {
                                        strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                    }
                                    break;
                                case 757362655:
                                    if (str37.equals("conversation_mode")) {
                                        strE = str45;
                                    } else {
                                        strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                    }
                                    break;
                                case 1317356030:
                                    if (str37.equals(obj7)) {
                                        strE = str45;
                                    } else {
                                        strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                    }
                                    break;
                                default:
                                    strE = str45;
                                    break;
                            }
                            String str611116 = c0320Db10.b;
                            String str611117 = c0320Db12.b;
                            List list111119 = AbstractC0216Cb1.a;
                            iC2 = AbstractC0094Ax.C(i6);
                            if (iC2 == 0) {
                                str39 = "Abhi se lagu.";
                            } else if (iC2 == 1) {
                                str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (iC2 != 2) {
                                    throw new C6288nN();
                                }
                                str39 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str611116, " → "), str611117, ". ", str39, strE), true);
                        }
                    }
                    return xu2;
                }
                str21 = str20;
                bool3 = bool;
                xu = xu2;
                obj13 = obj13;
                c6347nb1H = null;
                if (c6347nb1H != null) {
                    if (str8 == null) {
                        str22 = str45;
                    } else {
                        str22 = str8;
                    }
                    if (AbstractC8011tn2.o(str22)) {
                        str22 = "next";
                    }
                } else {
                    str22 = null;
                }
                if (c6347nb1H != null) {
                    c7151qb1 = new C7151qb1(c6347nb1H);
                } else {
                    c7151qb1 = abstractC7686sb1K;
                }
                if (c7151qb1 instanceof C7151qb1) {
                    str23 = str17;
                    c0320Db6 = c0320Db3;
                    str24 = str21;
                    if (c7151qb1 instanceof C7418rb1) {
                        if (str8 == null) {
                            str26 = str45;
                        } else {
                            str26 = str8;
                        }
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str26, "' se kai milte hain: ", AbstractC6552oM.Q(AbstractC6552oM.l0(((C7418rb1) c7151qb1).a, 14), ", ", null, null, C9557za1.e0, 30), ". User se poochho kaunsa."), false);
                        if (AbstractC8011tn2.o("ambiguous")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "ambiguous");
                        return jSONObjectR5;
                    }
                    if (c7151qb1.equals(C6883pb1.a)) {
                        throw new C6288nN();
                    }
                    if (str8 == null) {
                        str8 = str45;
                    }
                    String strQ15 = AbstractC6552oM.Q(AbstractC6552oM.l0(list, 14), ", ", null, null, C9557za1.f0, 30);
                    String str51111115 = c0320Db6.b;
                    if (AbstractC2894ag3.b(str19, str24)) {
                        str25 = " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi.";
                    } else {
                        str25 = str45;
                    }
                    StringBuilder sb1111 = new StringBuilder();
                    AbstractC0707Gu0.p(sb1111, c7954tb4.b, " me '", str8, "' nahi hai. Choices: ");
                    AbstractC0707Gu0.p(sb1111, strQ15, ". (Abhi: ", str51111115, ")");
                    sb1111.append(str25);
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", sb1111.toString(), false);
                    if (AbstractC8011tn2.o(str23)) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", str23);
                    return jSONObjectR4;
                }
                if (c7954tb4.e instanceof C4741hb1) {
                    c6347nb1 = ((C7151qb1) c7151qb1).a;
                    if (!AbstractC2894ag3.b(c6347nb1.a, c0320Db3.a)) {
                        c1567Pb1 = c1567Pb1;
                        if (i5 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1567Pb1.R = r5;
                        c1567Pb1.S = c7954tb4;
                        Boolean bool113 = bool3;
                        c1567Pb1.T = bool113;
                        c1567Pb1.U = c0320Db3;
                        c1567Pb1.V = str22;
                        c1567Pb1.W = c7151qb1;
                        c1567Pb1.b0 = 7;
                        String str51111116 = c6347nb1.a;
                        str15 = str17;
                        str28 = str22;
                        str43 = str21;
                        bool4 = bool113;
                        c0320Db8 = c0320Db3;
                        objK2 = r5.k(c7954tb4, null, z, str51111116, c1567Pb1);
                        xu2 = xu;
                        if (objK2 != xu2) {
                            c7954tb5 = c7954tb4;
                            abstractC7686sb1 = c7151qb1;
                            str29 = str28;
                            r7 = r5;
                            jSONObject2 = (JSONObject) objK2;
                            if (jSONObject2 != null) {
                                return jSONObject2;
                            }
                            c0320Db7 = c0320Db8;
                            bool = bool4;
                            String str51111117 = str29;
                            c7151qb1 = abstractC7686sb1;
                            c7954tb4 = c7954tb5;
                            str27 = str51111117;
                            r6 = r7;
                            c7151qb2 = (C7151qb1) c7151qb1;
                            C6347nb1 c6347nb118 = c7151qb2.a;
                            String str51111118 = c6347nb118.a;
                            list4 = c6347nb118.b;
                            if (1 <= AbstractC6820pM.f(list4)) {
                                obj10 = list4.get(1);
                            } else {
                                obj10 = c7151qb2.a.a;
                            }
                            c0320Db5 = new C0320Db1(str51111118, (String) obj10);
                            c0320Db3 = c0320Db7;
                            str16 = str27;
                            c7954tb4 = c7954tb4;
                            r4 = r6;
                            str31 = c0320Db3.a;
                            str32 = c0320Db5.a;
                            if (AbstractC2894ag3.b(str32, str31)) {
                                jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                                if (AbstractC8011tn2.o(str42)) {
                                    return jSONObjectR8;
                                }
                                jSONObjectR8.put("_reason", str42);
                                return jSONObjectR8;
                            }
                            obj7 = "voice_guardian";
                            str33 = str43;
                            if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                                obj4 = obj4;
                                if (AbstractC2894ag3.b(str32, obj4)) {
                                    C9238yN2 c9238yN16 = C9238yN2.a;
                                    nu1 = Boolean.valueOf(C9238yN2.y());
                                    bool5 = Boolean.FALSE;
                                    z6 = nu1 instanceof NU1;
                                    obj9 = nu1;
                                    if (z6) {
                                        obj9 = bool5;
                                    }
                                    if (!((Boolean) obj9).booleanValue()) {
                                        jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                                        if (AbstractC8011tn2.o(str15)) {
                                            return jSONObjectR7;
                                        }
                                        jSONObjectR7.put("_reason", str15);
                                        return jSONObjectR7;
                                    }
                                } else {
                                    obj4 = obj4;
                                }
                            }
                            List list1111110 = AbstractC0216Cb1.a;
                            zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                            context = r4.a;
                            if (zEquals) {
                                Ke3.d(context, "keep_guardian_monitor", true);
                            }
                            obj8 = obj13;
                            if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                                gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                                Set set15 = CC2.a;
                                if (!CC2.a(gb2, EnumC3872eL1.P)) {
                                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                                        return jSONObjectR6;
                                    }
                                    jSONObjectR6.put("_reason", "blocked_by_policy");
                                    return jSONObjectR6;
                                }
                            }
                            c1567Pb1.R = r4;
                            c1567Pb1.S = c7954tb4;
                            c1567Pb1.T = c0320Db3;
                            c1567Pb1.U = str16;
                            c1567Pb1.V = c0320Db5;
                            c1567Pb1.W = null;
                            c1567Pb1.Y = zEquals;
                            c1567Pb1.b0 = 8;
                            if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                                r22 = r4;
                                z5 = zEquals;
                                c7954tb6 = c7954tb4;
                                r9 = r22;
                                c0320Db10 = c0320Db3;
                                str34 = str16;
                                c0320Db9 = c0320Db5;
                                nu2 = UG2.a;
                                c1567Pb1.R = r9;
                                c1567Pb1.S = c7954tb6;
                                c1567Pb1.T = c0320Db10;
                                c1567Pb1.U = str34;
                                c1567Pb1.V = c0320Db9;
                                c1567Pb1.W = nu2;
                                c1567Pb1.Y = z5;
                                c1567Pb1.b0 = 9;
                                objG3 = r9.g(c7954tb6, c1567Pb1);
                                if (objG3 != xu2) {
                                    c0320Db11 = c0320Db9;
                                    c7954tb7 = c7954tb6;
                                    objG4 = objG3;
                                    r9 = r9;
                                    nu3 = (C0320Db1) objG4;
                                    r10 = r9;
                                    obj11 = nu3;
                                    if (obj11 instanceof NU1) {
                                        obj11 = null;
                                    }
                                    c0320Db12 = (C0320Db1) obj11;
                                    if (!(nu2 instanceof NU1)) {
                                        z7 = false;
                                    } else {
                                        if (c0320Db12 != null) {
                                            str41 = c0320Db12.a;
                                        } else {
                                            str41 = null;
                                        }
                                        if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                    }
                                    File file17 = AbstractC3806e6.a;
                                    String str611118 = c7954tb7.a;
                                    i6 = c7954tb7.f;
                                    if (i6 == 1) {
                                        str35 = "NOW";
                                    } else if (i6 == 2) {
                                        str35 = "NEXT_SESSION";
                                    } else {
                                        if (i6 != 3) {
                                            throw null;
                                        }
                                        str35 = "NEXT_BOOT";
                                    }
                                    String lowerCase17 = str35.toLowerCase(Locale.ROOT);
                                    z8 = z5;
                                    StringBuilder sb1112 = new StringBuilder("SETTINGS set key=");
                                    sb1112.append(str611118);
                                    sb1112.append(" ok=");
                                    sb1112.append(z7);
                                    sb1112.append(" applies=");
                                    AbstractC0094Ax.y(sb1112, lowerCase17);
                                    str36 = c7954tb7.b;
                                    if (!z7) {
                                        if (c0320Db12 != null) {
                                            str40 = c0320Db10.b;
                                        } else {
                                            str40 = c0320Db10.b;
                                        }
                                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                        if (AbstractC8011tn2.o("error")) {
                                            return jSONObjectR9;
                                        }
                                        jSONObjectR9.put("_reason", "error");
                                        return jSONObjectR9;
                                    }
                                    str37 = c7954tb7.a;
                                    switch (str37.hashCode()) {
                                        case -2076339863:
                                            if (!str37.equals("battery_saver_wake_word")) {
                                            }
                                            break;
                                        case -1613589672:
                                            if (str37.equals("language")) {
                                                strE = str45;
                                            } else {
                                                Object obj1111 = BG2.a;
                                                Context context18 = r10.a;
                                                C8128uE0 c8128uE16 = EnumC8942xG2.P;
                                                strA = BG2.a(context18);
                                                c8128uE16.getClass();
                                                if (C8128uE0.f(strA) == null) {
                                                    strE = " App ki screens bhi isi bhasha me ho gayi.";
                                                } else {
                                                    strE = str45;
                                                }
                                            }
                                            break;
                                        case -1186110119:
                                            if (!str37.equals("auto_update")) {
                                            }
                                            break;
                                        case -870907421:
                                            if (!str37.equals("battery_saver")) {
                                            }
                                            break;
                                        case -209667601:
                                            if (str37.equals(obj3)) {
                                                strE = str45;
                                            } else {
                                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                            }
                                            break;
                                        case -163871951:
                                            if (str37.equals("recording_mode")) {
                                                strE = str45;
                                            } else {
                                                strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                            }
                                            break;
                                        case 112386354:
                                            if (str37.equals(str33)) {
                                                strE = str45;
                                            } else {
                                                if (str34 != null) {
                                                    strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                                } else {
                                                    strH = str45;
                                                }
                                                nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                                bool6 = Boolean.FALSE;
                                                z9 = nu4 instanceof NU1;
                                                obj12 = nu4;
                                                if (z9) {
                                                    obj12 = bool6;
                                                }
                                                if (((Boolean) obj12).booleanValue()) {
                                                    str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                                } else {
                                                    str38 = str45;
                                                }
                                                strE = AbstractC3708dj.j(strH, str38);
                                            }
                                            break;
                                        case 253745996:
                                            if (str37.equals(obj8)) {
                                                strE = str45;
                                            } else {
                                                strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                            }
                                            break;
                                        case 757362655:
                                            if (str37.equals("conversation_mode")) {
                                                strE = str45;
                                            } else {
                                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                            }
                                            break;
                                        case 1317356030:
                                            if (str37.equals(obj7)) {
                                                strE = str45;
                                            } else {
                                                strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                            }
                                            break;
                                        default:
                                            strE = str45;
                                            break;
                                    }
                                    String str611119 = c0320Db10.b;
                                    String str6111110 = c0320Db12.b;
                                    List list1111111 = AbstractC0216Cb1.a;
                                    iC2 = AbstractC0094Ax.C(i6);
                                    if (iC2 == 0) {
                                        str39 = "Abhi se lagu.";
                                    } else if (iC2 == 1) {
                                        str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                                    } else {
                                        if (iC2 != 2) {
                                            throw new C6288nN();
                                        }
                                        str39 = "Ye phone agli baar restart hone pe kaam karega.";
                                    }
                                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str611119, " → "), str6111110, ". ", str39, strE), true);
                                }
                            }
                        }
                    }
                    return xu2;
                }
                str27 = str22;
                str15 = str17;
                str43 = str21;
                xu2 = xu;
                c1567Pb1 = c1567Pb1;
                c0320Db7 = c0320Db3;
                bool = bool3;
                r6 = r5;
                c7151qb2 = (C7151qb1) c7151qb1;
                C6347nb1 c6347nb119 = c7151qb2.a;
                String str51111119 = c6347nb119.a;
                list4 = c6347nb119.b;
                if (1 <= AbstractC6820pM.f(list4)) {
                    obj10 = list4.get(1);
                } else {
                    obj10 = c7151qb2.a.a;
                }
                c0320Db5 = new C0320Db1(str51111119, (String) obj10);
                c0320Db3 = c0320Db7;
                str16 = str27;
                c7954tb4 = c7954tb4;
                r4 = r6;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN17 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list1111112 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set16 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file18 = AbstractC3806e6.a;
                        String str6111111 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase18 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb1113 = new StringBuilder("SETTINGS set key=");
                        sb1113.append(str6111111);
                        sb1113.append(" ok=");
                        sb1113.append(z7);
                        sb1113.append(" applies=");
                        AbstractC0094Ax.y(sb1113, lowerCase18);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj1112 = BG2.a;
                                    Context context19 = r10.a;
                                    C8128uE0 c8128uE17 = EnumC8942xG2.P;
                                    strA = BG2.a(context19);
                                    c8128uE17.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str6111112 = c0320Db10.b;
                        String str6111113 = c0320Db12.b;
                        List list1111113 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str6111112, " → "), str6111113, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 7:
                AbstractC7686sb1 abstractC7686sb2 = (AbstractC7686sb1) c1567Pb1.W;
                String str79 = (String) c1567Pb1.V;
                C0320Db1 c0320Db21 = (C0320Db1) c1567Pb1.U;
                Boolean bool22 = (Boolean) c1567Pb1.T;
                c7954tb5 = (C7954tb1) c1567Pb1.S;
                C2191Vb1 c2191Vb6 = (C2191Vb1) c1567Pb1.R;
                Gg3.i(objG4);
                bool4 = bool22;
                str45 = "";
                str10 = " hai — kuch nahi badla.";
                obj3 = "voice_engine";
                obj4 = "on";
                xu2 = xu2;
                str43 = "voice";
                c1567Pb1 = c1567Pb1;
                str29 = str79;
                str15 = "needs_input";
                objK2 = objG4;
                c0320Db8 = c0320Db21;
                obj13 = obj13;
                str14 = " pehle se hi ";
                r7 = c2191Vb6;
                abstractC7686sb1 = abstractC7686sb2;
                str42 = "nothing_to_do";
                jSONObject2 = (JSONObject) objK2;
                if (jSONObject2 != null) {
                    return jSONObject2;
                }
                c0320Db7 = c0320Db8;
                bool = bool4;
                String str511111110 = str29;
                c7151qb1 = abstractC7686sb1;
                c7954tb4 = c7954tb5;
                str27 = str511111110;
                r6 = r7;
                c7151qb2 = (C7151qb1) c7151qb1;
                C6347nb1 c6347nb1110 = c7151qb2.a;
                String str511111111 = c6347nb1110.a;
                list4 = c6347nb1110.b;
                if (1 <= AbstractC6820pM.f(list4)) {
                    obj10 = list4.get(1);
                } else {
                    obj10 = c7151qb2.a.a;
                }
                c0320Db5 = new C0320Db1(str511111111, (String) obj10);
                c0320Db3 = c0320Db7;
                str16 = str27;
                c7954tb4 = c7954tb4;
                r4 = r6;
                str31 = c0320Db3.a;
                str32 = c0320Db5.a;
                if (AbstractC2894ag3.b(str32, str31)) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(c7954tb4.b, str14), c0320Db3.b, str10), true);
                    if (AbstractC8011tn2.o(str42)) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", str42);
                    return jSONObjectR8;
                }
                obj7 = "voice_guardian";
                str33 = str43;
                if (AbstractC2894ag3.b(c7954tb4.a, obj7)) {
                    obj4 = obj4;
                    if (AbstractC2894ag3.b(str32, obj4)) {
                        C9238yN2 c9238yN18 = C9238yN2.a;
                        nu1 = Boolean.valueOf(C9238yN2.y());
                        bool5 = Boolean.FALSE;
                        z6 = nu1 instanceof NU1;
                        obj9 = nu1;
                        if (z6) {
                            obj9 = bool5;
                        }
                        if (!((Boolean) obj9).booleanValue()) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Voice Guardian abhi on NAHI kiya: owner ki awaaz abhi save nahi hai, uske bina ye kisi ko pehchan nahi sakta. User ko ek line me bolo: \"Pehle 'meri awaaz save karlo' bolo, wo Guardian khud chalu kar deta hai.\"", false);
                            if (AbstractC8011tn2.o(str15)) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", str15);
                            return jSONObjectR7;
                        }
                    } else {
                        obj4 = obj4;
                    }
                }
                List list1111114 = AbstractC0216Cb1.a;
                zEquals = AbstractC0216Cb1.l(c7954tb4, bool, r4.i(), false, null).equals(C8222ub1.e);
                context = r4.a;
                if (zEquals) {
                    Ke3.d(context, "keep_guardian_monitor", true);
                }
                obj8 = obj13;
                if (AbstractC2894ag3.b(c7954tb4.a, obj8)) {
                    gb2 = (GB2) WM0.w.v(context).p.O.getValue();
                    Set set17 = CC2.a;
                    if (!CC2.a(gb2, EnumC3872eL1.P)) {
                        jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR6;
                        }
                        jSONObjectR6.put("_reason", "blocked_by_policy");
                        return jSONObjectR6;
                    }
                }
                c1567Pb1.R = r4;
                c1567Pb1.S = c7954tb4;
                c1567Pb1.T = c0320Db3;
                c1567Pb1.U = str16;
                c1567Pb1.V = c0320Db5;
                c1567Pb1.W = null;
                c1567Pb1.Y = zEquals;
                c1567Pb1.b0 = 8;
                if (r4.s(c7954tb4, str32, c1567Pb1) != xu2) {
                    r22 = r4;
                    z5 = zEquals;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file19 = AbstractC3806e6.a;
                        String str6111114 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase19 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb1114 = new StringBuilder("SETTINGS set key=");
                        sb1114.append(str6111114);
                        sb1114.append(" ok=");
                        sb1114.append(z7);
                        sb1114.append(" applies=");
                        AbstractC0094Ax.y(sb1114, lowerCase19);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj1113 = BG2.a;
                                    Context context110 = r10.a;
                                    C8128uE0 c8128uE18 = EnumC8942xG2.P;
                                    strA = BG2.a(context110);
                                    c8128uE18.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str6111115 = c0320Db10.b;
                        String str6111116 = c0320Db12.b;
                        List list1111115 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str6111115, " → "), str6111116, ". ", str39, strE), true);
                    }
                }
                return xu2;
            case 8:
                z5 = c1567Pb1.Y;
                c0320Db5 = (C0320Db1) c1567Pb1.V;
                String str80 = (String) c1567Pb1.U;
                c0320Db3 = (C0320Db1) c1567Pb1.T;
                c7954tb4 = (C7954tb1) c1567Pb1.S;
                r22 = (C2191Vb1) c1567Pb1.R;
                try {
                    Gg3.i(objG4);
                    str45 = "";
                    str16 = str80;
                    obj3 = "voice_engine";
                    obj4 = "on";
                    xu2 = xu2;
                    str33 = "voice";
                    obj7 = "voice_guardian";
                    obj8 = obj13;
                    c1567Pb1 = c1567Pb1;
                    r22 = r22;
                    c7954tb6 = c7954tb4;
                    r9 = r22;
                    c0320Db10 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = UG2.a;
                } catch (Throwable th7) {
                    th = th7;
                    str45 = "";
                    str16 = str80;
                    obj3 = "voice_engine";
                    obj4 = "on";
                    xu2 = xu2;
                    str33 = "voice";
                    obj7 = "voice_guardian";
                    obj8 = obj13;
                    c1567Pb1 = c1567Pb1;
                    r9 = r22;
                    C0320Db1 c0320Db111 = c0320Db3;
                    str34 = str16;
                    c0320Db9 = c0320Db5;
                    nu2 = new NU1(th);
                    c7954tb6 = c7954tb4;
                    c0320Db10 = c0320Db111;
                    c1567Pb1.R = r9;
                    c1567Pb1.S = c7954tb6;
                    c1567Pb1.T = c0320Db10;
                    c1567Pb1.U = str34;
                    c1567Pb1.V = c0320Db9;
                    c1567Pb1.W = nu2;
                    c1567Pb1.Y = z5;
                    c1567Pb1.b0 = 9;
                    objG3 = r9.g(c7954tb6, c1567Pb1);
                    if (objG3 != xu2) {
                        c0320Db11 = c0320Db9;
                        c7954tb7 = c7954tb6;
                        objG4 = objG3;
                        r9 = r9;
                        nu3 = (C0320Db1) objG4;
                        r10 = r9;
                        obj11 = nu3;
                        if (obj11 instanceof NU1) {
                            obj11 = null;
                        }
                        c0320Db12 = (C0320Db1) obj11;
                        if (!(nu2 instanceof NU1)) {
                            z7 = false;
                        } else {
                            if (c0320Db12 != null) {
                                str41 = c0320Db12.a;
                            } else {
                                str41 = null;
                            }
                            if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                        File file110 = AbstractC3806e6.a;
                        String str6111117 = c7954tb7.a;
                        i6 = c7954tb7.f;
                        if (i6 == 1) {
                            str35 = "NOW";
                        } else if (i6 == 2) {
                            str35 = "NEXT_SESSION";
                        } else {
                            if (i6 != 3) {
                                throw null;
                            }
                            str35 = "NEXT_BOOT";
                        }
                        String lowerCase110 = str35.toLowerCase(Locale.ROOT);
                        z8 = z5;
                        StringBuilder sb1115 = new StringBuilder("SETTINGS set key=");
                        sb1115.append(str6111117);
                        sb1115.append(" ok=");
                        sb1115.append(z7);
                        sb1115.append(" applies=");
                        AbstractC0094Ax.y(sb1115, lowerCase110);
                        str36 = c7954tb7.b;
                        if (!z7) {
                            if (c0320Db12 != null) {
                                str40 = c0320Db10.b;
                            } else {
                                str40 = c0320Db10.b;
                            }
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "error");
                            return jSONObjectR9;
                        }
                        str37 = c7954tb7.a;
                        switch (str37.hashCode()) {
                            case -2076339863:
                                if (!str37.equals("battery_saver_wake_word")) {
                                }
                                break;
                            case -1613589672:
                                if (str37.equals("language")) {
                                    strE = str45;
                                } else {
                                    Object obj1114 = BG2.a;
                                    Context context111 = r10.a;
                                    C8128uE0 c8128uE19 = EnumC8942xG2.P;
                                    strA = BG2.a(context111);
                                    c8128uE19.getClass();
                                    if (C8128uE0.f(strA) == null) {
                                        strE = " App ki screens bhi isi bhasha me ho gayi.";
                                    } else {
                                        strE = str45;
                                    }
                                }
                                break;
                            case -1186110119:
                                if (!str37.equals("auto_update")) {
                                }
                                break;
                            case -870907421:
                                if (!str37.equals("battery_saver")) {
                                }
                                break;
                            case -209667601:
                                if (str37.equals(obj3)) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case -163871951:
                                if (str37.equals("recording_mode")) {
                                    strE = str45;
                                } else {
                                    strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                                }
                                break;
                            case 112386354:
                                if (str37.equals(str33)) {
                                    strE = str45;
                                } else {
                                    if (str34 != null) {
                                        strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                    } else {
                                        strH = str45;
                                    }
                                    nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                    bool6 = Boolean.FALSE;
                                    z9 = nu4 instanceof NU1;
                                    obj12 = nu4;
                                    if (z9) {
                                        obj12 = bool6;
                                    }
                                    if (((Boolean) obj12).booleanValue()) {
                                        str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                    } else {
                                        str38 = str45;
                                    }
                                    strE = AbstractC3708dj.j(strH, str38);
                                }
                                break;
                            case 253745996:
                                if (str37.equals(obj8)) {
                                    strE = str45;
                                } else {
                                    strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                }
                                break;
                            case 757362655:
                                if (str37.equals("conversation_mode")) {
                                    strE = str45;
                                } else {
                                    strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                                }
                                break;
                            case 1317356030:
                                if (str37.equals(obj7)) {
                                    strE = str45;
                                } else {
                                    strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                                }
                                break;
                            default:
                                strE = str45;
                                break;
                        }
                        String str6111118 = c0320Db10.b;
                        String str6111119 = c0320Db12.b;
                        List list1111116 = AbstractC0216Cb1.a;
                        iC2 = AbstractC0094Ax.C(i6);
                        if (iC2 == 0) {
                            str39 = "Abhi se lagu.";
                        } else if (iC2 == 1) {
                            str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str39 = "Ye phone agli baar restart hone pe kaam karega.";
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str6111118, " → "), str6111119, ". ", str39, strE), true);
                    }
                    return xu2;
                }
                c1567Pb1.R = r9;
                c1567Pb1.S = c7954tb6;
                c1567Pb1.T = c0320Db10;
                c1567Pb1.U = str34;
                c1567Pb1.V = c0320Db9;
                c1567Pb1.W = nu2;
                c1567Pb1.Y = z5;
                c1567Pb1.b0 = 9;
                objG3 = r9.g(c7954tb6, c1567Pb1);
                if (objG3 != xu2) {
                    c0320Db11 = c0320Db9;
                    c7954tb7 = c7954tb6;
                    objG4 = objG3;
                    r9 = r9;
                    nu3 = (C0320Db1) objG4;
                    r10 = r9;
                    obj11 = nu3;
                    if (obj11 instanceof NU1) {
                        obj11 = null;
                    }
                    c0320Db12 = (C0320Db1) obj11;
                    if (!(nu2 instanceof NU1)) {
                        z7 = false;
                    } else {
                        if (c0320Db12 != null) {
                            str41 = c0320Db12.a;
                        } else {
                            str41 = null;
                        }
                        if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    File file111 = AbstractC3806e6.a;
                    String str61111110 = c7954tb7.a;
                    i6 = c7954tb7.f;
                    if (i6 == 1) {
                        str35 = "NOW";
                    } else if (i6 == 2) {
                        str35 = "NEXT_SESSION";
                    } else {
                        if (i6 != 3) {
                            throw null;
                        }
                        str35 = "NEXT_BOOT";
                    }
                    String lowerCase111 = str35.toLowerCase(Locale.ROOT);
                    z8 = z5;
                    StringBuilder sb1116 = new StringBuilder("SETTINGS set key=");
                    sb1116.append(str61111110);
                    sb1116.append(" ok=");
                    sb1116.append(z7);
                    sb1116.append(" applies=");
                    AbstractC0094Ax.y(sb1116, lowerCase111);
                    str36 = c7954tb7.b;
                    if (!z7) {
                        if (c0320Db12 != null) {
                            str40 = c0320Db10.b;
                        } else {
                            str40 = c0320Db10.b;
                        }
                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR9;
                        }
                        jSONObjectR9.put("_reason", "error");
                        return jSONObjectR9;
                    }
                    str37 = c7954tb7.a;
                    switch (str37.hashCode()) {
                        case -2076339863:
                            if (!str37.equals("battery_saver_wake_word")) {
                            }
                            break;
                        case -1613589672:
                            if (str37.equals("language")) {
                                strE = str45;
                            } else {
                                Object obj1115 = BG2.a;
                                Context context112 = r10.a;
                                C8128uE0 c8128uE110 = EnumC8942xG2.P;
                                strA = BG2.a(context112);
                                c8128uE110.getClass();
                                if (C8128uE0.f(strA) == null) {
                                    strE = " App ki screens bhi isi bhasha me ho gayi.";
                                } else {
                                    strE = str45;
                                }
                            }
                            break;
                        case -1186110119:
                            if (!str37.equals("auto_update")) {
                            }
                            break;
                        case -870907421:
                            if (!str37.equals("battery_saver")) {
                            }
                            break;
                        case -209667601:
                            if (str37.equals(obj3)) {
                                strE = str45;
                            } else {
                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                            }
                            break;
                        case -163871951:
                            if (str37.equals("recording_mode")) {
                                strE = str45;
                            } else {
                                strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                            }
                            break;
                        case 112386354:
                            if (str37.equals(str33)) {
                                strE = str45;
                            } else {
                                if (str34 != null) {
                                    strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                } else {
                                    strH = str45;
                                }
                                nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                bool6 = Boolean.FALSE;
                                z9 = nu4 instanceof NU1;
                                obj12 = nu4;
                                if (z9) {
                                    obj12 = bool6;
                                }
                                if (((Boolean) obj12).booleanValue()) {
                                    str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                } else {
                                    str38 = str45;
                                }
                                strE = AbstractC3708dj.j(strH, str38);
                            }
                            break;
                        case 253745996:
                            if (str37.equals(obj8)) {
                                strE = str45;
                            } else {
                                strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                            }
                            break;
                        case 757362655:
                            if (str37.equals("conversation_mode")) {
                                strE = str45;
                            } else {
                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                            }
                            break;
                        case 1317356030:
                            if (str37.equals(obj7)) {
                                strE = str45;
                            } else {
                                strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                            }
                            break;
                        default:
                            strE = str45;
                            break;
                    }
                    String str61111111 = c0320Db10.b;
                    String str61111112 = c0320Db12.b;
                    List list1111117 = AbstractC0216Cb1.a;
                    iC2 = AbstractC0094Ax.C(i6);
                    if (iC2 == 0) {
                        str39 = "Abhi se lagu.";
                    } else if (iC2 == 1) {
                        str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                    } else {
                        if (iC2 != 2) {
                            throw new C6288nN();
                        }
                        str39 = "Ye phone agli baar restart hone pe kaam karega.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61111111, " → "), str61111112, ". ", str39, strE), true);
                }
                return xu2;
            case 9:
                z5 = c1567Pb1.Y;
                nu2 = c1567Pb1.W;
                c0320Db11 = (C0320Db1) c1567Pb1.V;
                str34 = (String) c1567Pb1.U;
                c0320Db10 = (C0320Db1) c1567Pb1.T;
                c7954tb7 = (C7954tb1) c1567Pb1.S;
                r9 = (C2191Vb1) c1567Pb1.R;
                try {
                    Gg3.i(objG4);
                    str45 = "";
                    obj3 = "voice_engine";
                    obj4 = "on";
                    str33 = "voice";
                    obj7 = "voice_guardian";
                    obj8 = obj13;
                    r9 = r9;
                    nu3 = (C0320Db1) objG4;
                    r10 = r9;
                    break;
                } catch (Throwable th8) {
                    th = th8;
                    str45 = "";
                    obj3 = "voice_engine";
                    obj4 = "on";
                    str33 = "voice";
                    obj7 = "voice_guardian";
                    obj8 = obj13;
                    nu3 = new NU1(th);
                    r10 = r9;
                    obj11 = nu3;
                    if (obj11 instanceof NU1) {
                        obj11 = null;
                    }
                    c0320Db12 = (C0320Db1) obj11;
                    if (!(nu2 instanceof NU1)) {
                        z7 = false;
                    } else {
                        if (c0320Db12 != null) {
                            str41 = c0320Db12.a;
                        } else {
                            str41 = null;
                        }
                        if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    File file112 = AbstractC3806e6.a;
                    String str61111113 = c7954tb7.a;
                    i6 = c7954tb7.f;
                    if (i6 == 1) {
                        str35 = "NOW";
                    } else if (i6 == 2) {
                        str35 = "NEXT_SESSION";
                    } else {
                        if (i6 != 3) {
                            throw null;
                        }
                        str35 = "NEXT_BOOT";
                    }
                    String lowerCase112 = str35.toLowerCase(Locale.ROOT);
                    z8 = z5;
                    StringBuilder sb1117 = new StringBuilder("SETTINGS set key=");
                    sb1117.append(str61111113);
                    sb1117.append(" ok=");
                    sb1117.append(z7);
                    sb1117.append(" applies=");
                    AbstractC0094Ax.y(sb1117, lowerCase112);
                    str36 = c7954tb7.b;
                    if (!z7) {
                        if (c0320Db12 != null) {
                            str40 = c0320Db10.b;
                        } else {
                            str40 = c0320Db10.b;
                        }
                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR9;
                        }
                        jSONObjectR9.put("_reason", "error");
                        return jSONObjectR9;
                    }
                    str37 = c7954tb7.a;
                    switch (str37.hashCode()) {
                        case -2076339863:
                            if (!str37.equals("battery_saver_wake_word")) {
                            }
                            break;
                        case -1613589672:
                            if (str37.equals("language")) {
                                strE = str45;
                            } else {
                                Object obj1116 = BG2.a;
                                Context context113 = r10.a;
                                C8128uE0 c8128uE111 = EnumC8942xG2.P;
                                strA = BG2.a(context113);
                                c8128uE111.getClass();
                                if (C8128uE0.f(strA) == null) {
                                    strE = " App ki screens bhi isi bhasha me ho gayi.";
                                } else {
                                    strE = str45;
                                }
                            }
                            break;
                        case -1186110119:
                            if (!str37.equals("auto_update")) {
                            }
                            break;
                        case -870907421:
                            if (!str37.equals("battery_saver")) {
                            }
                            break;
                        case -209667601:
                            if (str37.equals(obj3)) {
                                strE = str45;
                            } else {
                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                            }
                            break;
                        case -163871951:
                            if (str37.equals("recording_mode")) {
                                strE = str45;
                            } else {
                                strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                            }
                            break;
                        case 112386354:
                            if (str37.equals(str33)) {
                                strE = str45;
                            } else {
                                if (str34 != null) {
                                    strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                                } else {
                                    strH = str45;
                                }
                                nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                                bool6 = Boolean.FALSE;
                                z9 = nu4 instanceof NU1;
                                obj12 = nu4;
                                if (z9) {
                                    obj12 = bool6;
                                }
                                if (((Boolean) obj12).booleanValue()) {
                                    str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                                } else {
                                    str38 = str45;
                                }
                                strE = AbstractC3708dj.j(strH, str38);
                            }
                            break;
                        case 253745996:
                            if (str37.equals(obj8)) {
                                strE = str45;
                            } else {
                                strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                            }
                            break;
                        case 757362655:
                            if (str37.equals("conversation_mode")) {
                                strE = str45;
                            } else {
                                strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                            }
                            break;
                        case 1317356030:
                            if (str37.equals(obj7)) {
                                strE = str45;
                            } else {
                                strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                            }
                            break;
                        default:
                            strE = str45;
                            break;
                    }
                    String str61111114 = c0320Db10.b;
                    String str61111115 = c0320Db12.b;
                    List list1111118 = AbstractC0216Cb1.a;
                    iC2 = AbstractC0094Ax.C(i6);
                    if (iC2 == 0) {
                        str39 = "Abhi se lagu.";
                    } else if (iC2 == 1) {
                        str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                    } else {
                        if (iC2 != 2) {
                            throw new C6288nN();
                        }
                        str39 = "Ye phone agli baar restart hone pe kaam karega.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61111114, " → "), str61111115, ". ", str39, strE), true);
                }
                obj11 = nu3;
                if (obj11 instanceof NU1) {
                    obj11 = null;
                }
                c0320Db12 = (C0320Db1) obj11;
                if (!(nu2 instanceof NU1)) {
                    z7 = false;
                } else {
                    if (c0320Db12 != null) {
                        str41 = c0320Db12.a;
                    } else {
                        str41 = null;
                    }
                    if (AbstractC2894ag3.b(str41, c0320Db11.a)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                File file113 = AbstractC3806e6.a;
                String str61111116 = c7954tb7.a;
                i6 = c7954tb7.f;
                if (i6 == 1) {
                    str35 = "NOW";
                } else if (i6 == 2) {
                    str35 = "NEXT_SESSION";
                } else {
                    if (i6 != 3) {
                        throw null;
                    }
                    str35 = "NEXT_BOOT";
                }
                String lowerCase113 = str35.toLowerCase(Locale.ROOT);
                z8 = z5;
                StringBuilder sb1118 = new StringBuilder("SETTINGS set key=");
                sb1118.append(str61111116);
                sb1118.append(" ok=");
                sb1118.append(z7);
                sb1118.append(" applies=");
                AbstractC0094Ax.y(sb1118, lowerCase113);
                str36 = c7954tb7.b;
                if (!z7) {
                    if (c0320Db12 != null) {
                        str40 = c0320Db10.b;
                    } else {
                        str40 = c0320Db10.b;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str36, " save NAHI hua (abhi bhi ", str40, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR9;
                    }
                    jSONObjectR9.put("_reason", "error");
                    return jSONObjectR9;
                }
                str37 = c7954tb7.a;
                switch (str37.hashCode()) {
                    case -2076339863:
                        if (!str37.equals("battery_saver_wake_word")) {
                        }
                        break;
                    case -1613589672:
                        if (str37.equals("language")) {
                            strE = str45;
                        } else {
                            Object obj1117 = BG2.a;
                            Context context114 = r10.a;
                            C8128uE0 c8128uE112 = EnumC8942xG2.P;
                            strA = BG2.a(context114);
                            c8128uE112.getClass();
                            if (C8128uE0.f(strA) == null) {
                                strE = " App ki screens bhi isi bhasha me ho gayi.";
                            } else {
                                strE = str45;
                            }
                        }
                        break;
                    case -1186110119:
                        if (!str37.equals("auto_update")) {
                        }
                        break;
                    case -870907421:
                        if (!str37.equals("battery_saver")) {
                        }
                        break;
                    case -209667601:
                        if (str37.equals(obj3)) {
                            strE = str45;
                        } else {
                            strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                        }
                        break;
                    case -163871951:
                        if (str37.equals("recording_mode")) {
                            strE = str45;
                        } else {
                            strE = AbstractC6079mb1.e(" Echo guard bhi saath me ", c0320Db11.b, " hua (Settings jaisa).");
                        }
                        break;
                    case 112386354:
                        if (str37.equals(str33)) {
                            strE = str45;
                        } else {
                            if (str34 != null) {
                                strH = NK.h(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c0320Db12.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)");
                            } else {
                                strH = str45;
                            }
                            nu4 = Boolean.valueOf(C0675Gm0.u(6, r10.a, false) instanceof C4610h6);
                            bool6 = Boolean.FALSE;
                            z9 = nu4 instanceof NU1;
                            obj12 = nu4;
                            if (z9) {
                                obj12 = bool6;
                            }
                            if (((Boolean) obj12).booleanValue()) {
                                str38 = " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)";
                            } else {
                                str38 = str45;
                            }
                            strE = AbstractC3708dj.j(strH, str38);
                        }
                        break;
                    case 253745996:
                        if (str37.equals(obj8)) {
                            strE = str45;
                        } else {
                            strE = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                        }
                        break;
                    case 757362655:
                        if (str37.equals("conversation_mode")) {
                            strE = str45;
                        } else {
                            strE = " Settings → Voice engine me bhi ab yahi dikhega.";
                        }
                        break;
                    case 1317356030:
                        if (str37.equals(obj7)) {
                            strE = str45;
                        } else {
                            strE = " Ab main awaaz pehchan ke kaam karungi; band sirf Settings → Voice Guardian se hota hai.";
                        }
                        break;
                    default:
                        strE = str45;
                        break;
                }
                String str61111117 = c0320Db10.b;
                String str61111118 = c0320Db12.b;
                List list1111119 = AbstractC0216Cb1.a;
                iC2 = AbstractC0094Ax.C(i6);
                if (iC2 == 0) {
                    str39 = "Abhi se lagu.";
                } else if (iC2 == 1) {
                    str39 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                } else {
                    if (iC2 != 2) {
                        throw new C6288nN();
                    }
                    str39 = "Ye phone agli baar restart hone pe kaam karega.";
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("✓ ", str36, ": ", str61111117, " → "), str61111118, ". ", str39, strE), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static String l(boolean z) {
        return z ? "on" : "off";
    }

    public static JSONObject q(String str) throws JSONException {
        String strD = AbstractC0216Cb1.d(str);
        if (strD.length() > 0) {
            List list = AbstractC0216Cb1.b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strD2 = AbstractC0216Cb1.d((String) it.next());
                    if (strD.equals(strD2) || AbstractC5868ln2.x(strD, strD2, false)) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Sleep timer ab setting nahi hai: main chup rehne pe khud se nahi soti. Jab user 'so jao' bole ya mic band kare tabhi sleep. Kuch nahi badla.", false);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "not_found");
                        return jSONObjectR;
                    }
                }
            }
        }
        return null;
    }

    public static JSONObject r(String str) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str, "' naam ki koi Maya setting nahi mili. Awaaz se ye badal sakti hoon: ", AbstractC6552oM.Q(AbstractC0216Cb1.e(), ", ", null, null, C9557za1.g0, 30), ". Phone ki system setting ho to open_settings; volume ho to set_volume."), false);
        if (!AbstractC8011tn2.o("not_found")) {
            jSONObjectR.put("_reason", "not_found");
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C0840Ib1(jSONObject, this, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("maya_settings"));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0239 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x0242  */
    /* JADX WARN: Code duplicated, block: B:105:0x0245  */
    /* JADX WARN: Code duplicated, block: B:109:0x0253  */
    /* JADX WARN: Code duplicated, block: B:113:0x026b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0270  */
    /* JADX WARN: Code duplicated, block: B:189:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[LOOP:0: B:107:0x024d->B:190:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:96:0x021c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0226  */
    /* JADX WARN: Code duplicated, block: B:99:0x0229  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object g(C7954tb1 c7954tb1, InterfaceC4174fU interfaceC4174fU) {
        C0736Hb1 c0736Hb1;
        C2191Vb1 c2191Vb1;
        String str;
        String str2;
        String str3;
        String strH;
        C2191Vb1 c2191Vb2;
        List list;
        int iF;
        String str4;
        Object obj;
        if (interfaceC4174fU instanceof C0736Hb1) {
            c0736Hb1 = (C0736Hb1) interfaceC4174fU;
            int i2 = c0736Hb1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0736Hb1.V = i2 - Integer.MIN_VALUE;
            } else {
                c0736Hb1 = new C0736Hb1(this, interfaceC4174fU);
            }
        } else {
            c0736Hb1 = new C0736Hb1(this, interfaceC4174fU);
        }
        Object objD = c0736Hb1.T;
        XU xu = XU.O;
        int i3 = c0736Hb1.V;
        boolean z = true;
        if (i3 == 0) {
            Gg3.i(objD);
            S72 s72H = h();
            c0736Hb1.R = this;
            c0736Hb1.S = c7954tb1;
            c0736Hb1.V = 1;
            objD = AbstractC7301r83.d(s72H.f, c0736Hb1);
            if (objD == xu) {
                return xu;
            }
            c2191Vb1 = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objD);
                    return (C0320Db1) objD;
                }
                if (i3 == 3) {
                    Gg3.i(objD);
                    return (C0320Db1) objD;
                }
                if (i3 == 4) {
                    c2191Vb2 = c0736Hb1.R;
                    Gg3.i(objD);
                    boolean zBooleanValue = ((Boolean) objD).booleanValue();
                    c2191Vb2.getClass();
                    String strL = l(zBooleanValue);
                    return new C0320Db1(strL, strL);
                }
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
                if (((Boolean) objD).booleanValue()) {
                    str3 = "soul";
                } else {
                    str3 = "normal";
                }
                for (C6347nb1 c6347nb1 : AbstractC0216Cb1.k) {
                    if (AbstractC2894ag3.b(c6347nb1.a, str3)) {
                        list = c6347nb1.b;
                        iF = AbstractC6820pM.f(list);
                        str4 = c6347nb1.a;
                        if (1 <= iF) {
                            obj = list.get(1);
                        } else {
                            obj = str4;
                        }
                        return new C0320Db1(str4, (String) obj);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            c7954tb1 = c0736Hb1.S;
            c2191Vb1 = c0736Hb1.R;
            Gg3.i(objD);
        }
        C4205fb1 c4205fb1 = (C4205fb1) objD;
        String str5 = c7954tb1.a;
        Object obj2 = null;
        switch (str5.hashCode()) {
            case -2129824986:
                if (!str5.equals("floating_orb")) {
                    return null;
                }
                boolean z2 = c4205fb1.K;
                c2191Vb1.getClass();
                String strL2 = l(z2);
                return new C0320Db1(strL2, strL2);
            case -2101543925:
                if (!str5.equals("echo_guard")) {
                    return null;
                }
                boolean z3 = c4205fb1.z;
                c2191Vb1.getClass();
                String strL3 = l(z3);
                return new C0320Db1(strL3, strL3);
            case -2076339863:
                if (!str5.equals("battery_saver_wake_word")) {
                    return null;
                }
                String strL4 = l(Ke3.b(c2191Vb1.a).b);
                return new C0320Db1(strL4, strL4);
            case -1613589672:
                if (!str5.equals("language")) {
                    return null;
                }
                C3809e62 c3809e62 = S72.g;
                String str6 = c4205fb1.a0;
                c3809e62.getClass();
                QH0 qh0G = C3809e62.g(str6);
                return new C0320Db1(qh0G.a, qh0G.d);
            case -1187705900:
                if (!str5.equals("auto_unlock")) {
                    return null;
                }
                try {
                    z = c2191Vb1.a.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("auto_unlock", true);
                    break;
                } catch (Exception unused) {
                }
                String strL5 = l(z);
                return new C0320Db1(strL5, strL5);
            case -1186110119:
                if (!str5.equals("auto_update")) {
                    return null;
                }
                try {
                    z = c2191Vb1.a.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
                    break;
                } catch (Exception unused2) {
                }
                String strL6 = l(z);
                return new C0320Db1(strL6, strL6);
            case -1037596717:
                if (!str5.equals("text_size")) {
                    return null;
                }
                AX ax = AbstractC5651l00.a;
                C6946pp0 c6946pp0 = AbstractC8996xU0.a;
                C0632Gb1 c0632Gb1 = new C0632Gb1(2, null);
                c0736Hb1.R = null;
                c0736Hb1.S = null;
                c0736Hb1.V = 3;
                objD = AbstractC5030if3.h(c6946pp0, c0632Gb1, c0736Hb1);
                if (objD == xu) {
                    return xu;
                }
                return (C0320Db1) objD;
            case -870907421:
                if (!str5.equals("battery_saver")) {
                    return null;
                }
                String strL7 = l(Ke3.b(c2191Vb1.a).a);
                return new C0320Db1(strL7, strL7);
            case -681739346:
                if (!str5.equals("default_persona")) {
                    return null;
                }
                String str7 = c4205fb1.n;
                S72.g.getClass();
                Iterator it = C3809e62.e().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    str = c4205fb1.n;
                    if (zHasNext) {
                        Object next = it.next();
                        if (AbstractC2894ag3.b(((C5911ly1) next).O, str)) {
                            obj2 = next;
                        }
                    }
                }
                C5911ly1 c5911ly1 = (C5911ly1) obj2;
                if (c5911ly1 != null && (str2 = (String) c5911ly1.P) != null) {
                    str = str2;
                }
                return new C0320Db1(str7, str);
            case -450947798:
                if (!str5.equals("call_announce")) {
                    return null;
                }
                boolean z4 = c4205fb1.k;
                c2191Vb1.getClass();
                String strL8 = l(z4);
                return new C0320Db1(strL8, strL8);
            case -328926129:
                if (!str5.equals("memory_auto_save")) {
                    return null;
                }
                boolean z5 = c4205fb1.v;
                c2191Vb1.getClass();
                String strL9 = l(z5);
                return new C0320Db1(strL9, strL9);
            case -209667601:
                if (!str5.equals("voice_engine")) {
                    return null;
                }
                if (AbstractC8646w93.c(c2191Vb1.a).a) {
                    Set set = CC2.a;
                    if (CC2.a((GB2) WM0.w.v(c2191Vb1.a).p.O.getValue(), EnumC3872eL1.R)) {
                        str3 = "agentic";
                    } else if (AbstractC2894ag3.b(c4205fb1.r0, "gemini-3.8-live")) {
                        str3 = "mind";
                    } else {
                        S72 s72H2 = c2191Vb1.h();
                        c0736Hb1.R = null;
                        c0736Hb1.S = null;
                        c0736Hb1.V = 5;
                        objD = s72H2.W(c0736Hb1);
                        if (objD == xu) {
                            return xu;
                        }
                        if (((Boolean) objD).booleanValue()) {
                            str3 = "soul";
                        } else {
                            str3 = "normal";
                        }
                    }
                } else if (AbstractC2894ag3.b(c4205fb1.r0, "gemini-3.8-live")) {
                    str3 = "mind";
                } else {
                    S72 s72H3 = c2191Vb1.h();
                    c0736Hb1.R = null;
                    c0736Hb1.S = null;
                    c0736Hb1.V = 5;
                    objD = s72H3.W(c0736Hb1);
                    if (objD == xu) {
                        return xu;
                    }
                    if (((Boolean) objD).booleanValue()) {
                        str3 = "soul";
                    } else {
                        str3 = "normal";
                    }
                }
                while (r13.hasNext()) {
                    if (AbstractC2894ag3.b(c6347nb1.a, str3)) {
                        list = c6347nb1.b;
                        iF = AbstractC6820pM.f(list);
                        str4 = c6347nb1.a;
                        if (1 <= iF) {
                            obj = list.get(1);
                        } else {
                            obj = str4;
                        }
                        return new C0320Db1(str4, (String) obj);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case -163871951:
                if (!str5.equals("recording_mode")) {
                    return null;
                }
                boolean z6 = c4205fb1.x;
                c2191Vb1.getClass();
                String strL10 = l(z6);
                return new C0320Db1(strL10, strL10);
            case 110327241:
                if (!str5.equals("theme")) {
                    return null;
                }
                AX ax2 = AbstractC5651l00.a;
                C6946pp0 c6946pp1 = AbstractC8996xU0.a;
                C0528Fb1 c0528Fb1 = new C0528Fb1(2, null);
                c0736Hb1.R = null;
                c0736Hb1.S = null;
                c0736Hb1.V = 2;
                objD = AbstractC5030if3.h(c6946pp1, c0528Fb1, c0736Hb1);
                if (objD == xu) {
                    return xu;
                }
                return (C0320Db1) objD;
            case 112386354:
                if (!str5.equals("voice")) {
                    return null;
                }
                C3809e62 c3809e63 = S72.g;
                EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) c2191Vb1.b.a();
                c3809e63.getClass();
                String strJ = C3809e62.j(c4205fb1, enumC4104fC1);
                YO2 yo2A = BM2.a(strJ);
                if (yo2A != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(yo2A.a);
                    sb.append(" (");
                    strH = NK.h(sb, yo2A.b, ")");
                } else {
                    strH = strJ;
                }
                return new C0320Db1(strJ, strH);
            case 224120527:
                if (!str5.equals("edge_glow")) {
                    return null;
                }
                boolean z7 = c4205fb1.Z;
                c2191Vb1.getClass();
                String strL11 = l(z7);
                return new C0320Db1(strL11, strL11);
            case 253745996:
                if (!str5.equals("assistant_name")) {
                    return null;
                }
                String str8 = c4205fb1.H;
                return new C0320Db1(str8, AbstractC8011tn2.o(str8) ? "Maya (default)" : str8);
            case 353190686:
                if (!str5.equals("call_speaker")) {
                    return null;
                }
                C0402Dw c0402Dw = C0402Dw.a;
                String strL12 = l(C0402Dw.h(c2191Vb1.a));
                return new C0320Db1(strL12, strL12);
            case 550695807:
                if (!str5.equals("typing_speed")) {
                    return null;
                }
                String str9 = c4205fb1.f0;
                return new C0320Db1(str9, str9);
            case 757362655:
                if (!str5.equals("conversation_mode")) {
                    return null;
                }
                S72 s72H4 = c2191Vb1.h();
                c0736Hb1.R = c2191Vb1;
                c0736Hb1.S = null;
                c0736Hb1.V = 4;
                objD = s72H4.W(c0736Hb1);
                if (objD == xu) {
                    return xu;
                }
                c2191Vb2 = c2191Vb1;
                boolean zBooleanValue2 = ((Boolean) objD).booleanValue();
                c2191Vb2.getClass();
                String strL13 = l(zBooleanValue2);
                return new C0320Db1(strL13, strL13);
            case 1092346768:
                if (!str5.equals("realistic_typing")) {
                    return null;
                }
                boolean z8 = c4205fb1.d0;
                c2191Vb1.getClass();
                String strL14 = l(z8);
                return new C0320Db1(strL14, strL14);
            case 1094361717:
                if (!str5.equals("start_on_boot")) {
                    return null;
                }
                boolean z9 = c4205fb1.y;
                c2191Vb1.getClass();
                String strL15 = l(z9);
                return new C0320Db1(strL15, strL15);
            case 1317356030:
                if (!str5.equals("voice_guardian")) {
                    return null;
                }
                C9238yN2 c9238yN2 = C9238yN2.a;
                boolean zF = C9238yN2.F();
                c2191Vb1.getClass();
                String strL16 = l(zF);
                return new C0320Db1(strL16, strL16);
            default:
                return null;
        }
    }

    public final S72 h() {
        return S72.g.d(this.a);
    }

    public final boolean i() {
        Object nu1;
        try {
            C9238yN2 c9238yN2 = C9238yN2.a;
            nu1 = Boolean.valueOf(C9238yN2.F() && C9238yN2.y() && !Ke3.b(this.a).d);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0073 -> B:25:0x0076). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(defpackage.InterfaceC4174fU r18) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2191Vb1.j(fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(C7954tb1 c7954tb1, Boolean bool, boolean z, String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1152Lb1 c1152Lb1;
        C6615ob1 c6615ob1;
        String str2;
        String strJ;
        String str3;
        C7854tC2 c7854tC2;
        Object next;
        if (interfaceC4174fU instanceof C1152Lb1) {
            c1152Lb1 = (C1152Lb1) interfaceC4174fU;
            int i2 = c1152Lb1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1152Lb1.V = i2 - Integer.MIN_VALUE;
            } else {
                c1152Lb1 = new C1152Lb1(this, interfaceC4174fU);
            }
        } else {
            c1152Lb1 = new C1152Lb1(this, interfaceC4174fU);
        }
        Object objO = c1152Lb1.T;
        Object obj = XU.O;
        int i3 = c1152Lb1.V;
        if (i3 == 0) {
            Gg3.i(objO);
            String str4 = c7954tb1.g;
            if (str4 != null) {
                Iterator it = AbstractC0216Cb1.q.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((C6615ob1) next).a, str4));
                c6615ob1 = (C6615ob1) next;
            } else {
                c6615ob1 = null;
            }
            if (c6615ob1 == null || (str2 = c6615ob1.b) == null) {
                str2 = "Settings";
            }
            List list = AbstractC0216Cb1.a;
            N03 n03L = AbstractC0216Cb1.l(c7954tb1, bool, i(), z, str);
            if (n03L.equals(C8222ub1.d) ? true : n03L.equals(C8222ub1.e)) {
                return null;
            }
            if (n03L instanceof C9026xb1) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C9026xb1) n03L).d, " Kuch nahi badla."), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            boolean z2 = n03L instanceof C8758wb1;
            String str5 = c7954tb1.b;
            if (z2) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(str5, " ke liye alag tool hai: `"), ((C8758wb1) n03L).d, "` (run_tool se). Wahi tool abhi chalao, user ne jo kaha usi ke saath — is tool se kuch nahi badla."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2.put("_own_words", true);
            }
            if (n03L.equals(C8222ub1.f)) {
                strJ = AbstractC7055qD2.k(str5, " awaaz se nahi badalti — ye sirf ", str2, " me, user khud badle. Kuch nahi badla.");
            } else if (n03L instanceof C9294yb1) {
                String strL = l(!(bool != null ? bool.booleanValue() : true));
                String strL2 = l(bool != null ? bool.booleanValue() : true);
                String str6 = ((C9294yb1) n03L).d ? "sirf owner ki pehchani hui awaaz se hota hai (Voice Guardian on, unki awaaz saved, aur isi baat me unki awaaz pehchani gayi ho) - is baar wo pakka nahi hua, isliye " : "";
                StringBuilder sbC = AbstractC2868ab2.c(str5, " awaaz se sirf ", strL, " ho sakti hai; ", strL2);
                AbstractC0707Gu0.p(sbC, " ", str6, "user khud ", str2);
                sbC.append(" me kare. Kuch nahi badla.");
                strJ = sbC.toString();
            } else {
                if (!(n03L instanceof C8490vb1)) {
                    throw new C6288nN();
                }
                strJ = AbstractC1329Mu.j(AbstractC6079mb1.i(str5, " awaaz se sirf "), ((C8490vb1) n03L).d, " pe wapas ho sakta hai; Maya Soul, Maya Mind ya Advanced Agentic user khud ", str2, " me chune (wahan unki keemat pehle batayi jaati hai). Kuch nahi badla.");
            }
            C7854tC2 c7854tC3 = C7854tC2.a;
            c1152Lb1.R = c7854tC3;
            c1152Lb1.S = strJ;
            c1152Lb1.V = 1;
            objO = o(c7954tb1, c6615ob1, c1152Lb1);
            if (objO == obj) {
                return obj;
            }
            str3 = strJ;
            c7854tC2 = c7854tC3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = c1152Lb1.S;
            c7854tC2 = c1152Lb1.R;
            Gg3.i(objO);
        }
        String str7 = str3 + " " + objO + " Screens tap karke MAT badlo.";
        c7854tC2.getClass();
        return C7854tC2.b(str7, "blocked_by_policy", false);
    }

    public final List m(C7954tb1 c7954tb1) {
        ArrayList arrayList;
        String str = c7954tb1.a;
        int iHashCode = str.hashCode();
        Q50 q50 = Q50.O;
        switch (iHashCode) {
            case -1613589672:
                if (!str.equals("language")) {
                    return q50;
                }
                S72.g.getClass();
                List<QH0> list = S72.S0;
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                for (QH0 qh0 : list) {
                    String str2 = qh0.a;
                    List listI = AbstractC6820pM.i(str2, qh0.d);
                    List list2 = (List) h.get(qh0.a);
                    if (list2 == null) {
                        list2 = q50;
                    }
                    arrayList.add(new C6347nb1(str2, AbstractC6552oM.c0(list2, listI)));
                }
                break;
                break;
            case -1037596717:
                if (!str.equals("text_size")) {
                    return q50;
                }
                C5954m70 c5954m70 = EnumC7691sc1.V;
                arrayList = new ArrayList(AbstractC7088qM.r(c5954m70, 10));
                C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
                while (c2974b0.hasNext()) {
                    EnumC7691sc1 enumC7691sc1 = (EnumC7691sc1) c2974b0.next();
                    String str3 = enumC7691sc1.O;
                    List listI2 = AbstractC6820pM.i(str3, enumC7691sc1.P);
                    List list3 = (List) j.get(enumC7691sc1.O);
                    if (list3 == null) {
                        list3 = q50;
                    }
                    arrayList.add(new C6347nb1(str3, AbstractC6552oM.c0(list3, listI2)));
                }
                break;
                break;
            case -681739346:
                if (!str.equals("default_persona")) {
                    return q50;
                }
                S72.g.getClass();
                ArrayList<C5911ly1> arrayListE = C3809e62.e();
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayListE, 10));
                for (C5911ly1 c5911ly1 : arrayListE) {
                    String str4 = (String) c5911ly1.O;
                    arrayList2.add(new C6347nb1(str4, AbstractC6820pM.i(str4, (String) c5911ly1.P)));
                }
                return arrayList2;
            case -209667601:
                return !str.equals("voice_engine") ? q50 : AbstractC0216Cb1.k;
            case 110327241:
                if (!str.equals("theme")) {
                    return q50;
                }
                List<F91> list4 = AbstractC8227uc1.a;
                arrayList = new ArrayList(AbstractC7088qM.r(list4, 10));
                for (F91 f91 : list4) {
                    String str5 = f91.a;
                    List listI3 = AbstractC6820pM.i(str5, f91.b);
                    List list5 = (List) i.get(f91.a);
                    if (list5 == null) {
                        list5 = q50;
                    }
                    arrayList.add(new C6347nb1(str5, AbstractC6552oM.c0(list5, listI3)));
                }
                break;
                break;
            case 112386354:
                if (!str.equals("voice")) {
                    return q50;
                }
                List list6 = BM2.a;
                ArrayList<YO2> arrayList3 = AbstractC4640hC1.b((EnumC4104fC1) this.b.a()) ? BM2.b : BM2.c;
                ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                for (YO2 yo2 : arrayList3) {
                    String str6 = yo2.a;
                    arrayList4.add(new C6347nb1(str6, AbstractC6820pM.i(str6, yo2.b)));
                }
                return arrayList4;
            case 550695807:
                return !str.equals("typing_speed") ? q50 : AbstractC6820pM.i(new C6347nb1("slow", AbstractC6820pM.i("slow", "dheere", "dheema", "aaram se")), new C6347nb1("normal", AbstractC6820pM.i("normal", "medium", "default", "theek")), new C6347nb1("fast", AbstractC6820pM.i("fast", "tez", "jaldi", "quick")));
            default:
                return q50;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(InterfaceC4174fU interfaceC4174fU) {
        C1359Nb1 c1359Nb1;
        Object nu1;
        if (interfaceC4174fU instanceof C1359Nb1) {
            c1359Nb1 = (C1359Nb1) interfaceC4174fU;
            int i2 = c1359Nb1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1359Nb1.T = i2 - Integer.MIN_VALUE;
            } else {
                c1359Nb1 = new C1359Nb1(this, interfaceC4174fU);
            }
        } else {
            c1359Nb1 = new C1359Nb1(this, interfaceC4174fU);
        }
        Object objValueOf = c1359Nb1.R;
        Object obj = XU.O;
        int i3 = c1359Nb1.T;
        boolean z = false;
        if (i3 == 0) {
            Gg3.i(objValueOf);
            c1359Nb1.getClass();
            c1359Nb1.T = 1;
            objValueOf = Boolean.valueOf(c1359Nb1.P.N(EO0.P) != null);
            if (objValueOf == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objValueOf);
        }
        if (((Boolean) objValueOf).booleanValue()) {
            try {
                C9238yN2 c9238yN2 = C9238yN2.a;
                nu1 = Boolean.valueOf(C9238yN2.X());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(C7954tb1 c7954tb1, C6615ob1 c6615ob1, InterfaceC4174fU interfaceC4174fU) {
        C1463Ob1 c1463Ob1;
        Object nu1;
        C2191Vb1 c2191Vb1;
        C7954tb1 c7954tb2;
        C6615ob1 c6615ob2;
        int iOrdinal;
        if (interfaceC4174fU instanceof C1463Ob1) {
            c1463Ob1 = (C1463Ob1) interfaceC4174fU;
            int i2 = c1463Ob1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1463Ob1.W = i2 - Integer.MIN_VALUE;
            } else {
                c1463Ob1 = new C1463Ob1(this, interfaceC4174fU);
            }
        } else {
            c1463Ob1 = new C1463Ob1(this, interfaceC4174fU);
        }
        Object objValueOf = c1463Ob1.U;
        Object obj = XU.O;
        int i3 = c1463Ob1.W;
        if (i3 != 0) {
            if (i3 == 1) {
                c6615ob1 = c1463Ob1.T;
                c7954tb1 = (C7954tb1) c1463Ob1.S;
                c2191Vb1 = (C2191Vb1) c1463Ob1.R;
                Gg3.i(objValueOf);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6615ob2 = (C6615ob1) c1463Ob1.S;
                c7954tb2 = (C7954tb1) c1463Ob1.R;
                Gg3.i(objValueOf);
            }
            iOrdinal = ((EnumC0424Eb1) objValueOf).ordinal();
            if (iOrdinal != 0) {
                return AbstractC6079mb1.f("Maine ", c6615ob2.b, " abhi screen pe khol diya hai: user ko ek line me bolo wahan '", c7954tb2.b, "' ka switch khud badal lein. Page dobara mat kholna.");
            }
            if (iOrdinal != 1) {
                return AbstractC6079mb1.e("Phone locked hai, isliye ", c6615ob2.b, " nahi khola: user unlock karke bolein to khol dungi.");
            }
            if (iOrdinal == 2) {
                throw new C6288nN();
            }
            String str = c6615ob2.b;
            return AbstractC7055qD2.k(str, " screen pe nahi khul paaya (Android ne app ko saamne aane nahi diya): user Maya app me ", str, " khud kholein. 'Khul gaya' mat bolna.");
        }
        Gg3.i(objValueOf);
        if (c6615ob1 == null) {
            return "User chahe to Settings khol do (action=open).";
        }
        if (AbstractC2894ag3.b(c7954tb1.a, "girlfriend_mode")) {
            try {
                nu1 = Boolean.valueOf(Zf3.d(this.a));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.TRUE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                return "";
            }
        }
        c1463Ob1.R = this;
        c1463Ob1.S = c7954tb1;
        c1463Ob1.T = c6615ob1;
        c1463Ob1.W = 1;
        objValueOf = Boolean.valueOf(c1463Ob1.P.N(EO0.P) != null);
        if (objValueOf == obj) {
            return obj;
        }
        c2191Vb1 = this;
        if (!((Boolean) objValueOf).booleanValue()) {
            return "User chahe to page khol do (action=open).";
        }
        String str2 = c6615ob1.a;
        c1463Ob1.R = c7954tb1;
        c1463Ob1.S = c6615ob1;
        c1463Ob1.T = null;
        c1463Ob1.W = 2;
        objValueOf = c2191Vb1.p(str2, c1463Ob1);
        if (objValueOf == obj) {
            return obj;
        }
        C6615ob1 c6615ob3 = c6615ob1;
        c7954tb2 = c7954tb1;
        c6615ob2 = c6615ob3;
        iOrdinal = ((EnumC0424Eb1) objValueOf).ordinal();
        if (iOrdinal != 0) {
            return AbstractC6079mb1.f("Maine ", c6615ob2.b, " abhi screen pe khol diya hai: user ko ek line me bolo wahan '", c7954tb2.b, "' ka switch khud badal lein. Page dobara mat kholna.");
        }
        if (iOrdinal != 1) {
            return AbstractC6079mb1.e("Phone locked hai, isliye ", c6615ob2.b, " nahi khola: user unlock karke bolein to khol dungi.");
        }
        if (iOrdinal == 2) {
            throw new C6288nN();
        }
        String str3 = c6615ob2.b;
        return AbstractC7055qD2.k(str3, " screen pe nahi khul paaya (Android ne app ko saamne aane nahi diya): user Maya app me ", str3, " khud kholein. 'Khul gaya' mat bolna.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum p(String str, InterfaceC4174fU interfaceC4174fU) {
        C1671Qb1 c1671Qb1;
        long jElapsedRealtime;
        if (interfaceC4174fU instanceof C1671Qb1) {
            c1671Qb1 = (C1671Qb1) interfaceC4174fU;
            int i2 = c1671Qb1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1671Qb1.V = i2 - Integer.MIN_VALUE;
            } else {
                c1671Qb1 = new C1671Qb1(this, interfaceC4174fU);
            }
        } else {
            c1671Qb1 = new C1671Qb1(this, interfaceC4174fU);
        }
        Object obj = c1671Qb1.T;
        XU xu = XU.O;
        int i3 = c1671Qb1.V;
        if (i3 == 0) {
            Gg3.i(obj);
            if (!AbstractC4510gi3.j(this.a)) {
                return EnumC0424Eb1.P;
            }
            MainActivity.p0.i(str);
            if (!MainActivity.o0) {
                try {
                    this.a.startActivity(new Intent(this.a, (Class<?>) MainActivity.class).addFlags(805306368).putExtra("open_route", str));
                } catch (Throwable unused) {
                }
            }
            jElapsedRealtime = SystemClock.elapsedRealtime() + 4000;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c1671Qb1.S;
            str = c1671Qb1.R;
            Gg3.i(obj);
        }
        do {
            C7324rE0 c7324rE0 = MainActivity.n0;
            if ((MainActivity.o0 && AbstractC2894ag3.b(MainActivity.r0, str)) || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                boolean z = MainActivity.o0 && AbstractC2894ag3.b(MainActivity.r0, str);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("SETTINGS open route=" + str + " shown=" + z);
                return z ? EnumC0424Eb1.O : EnumC0424Eb1.Q;
            }
            c1671Qb1.R = str;
            c1671Qb1.S = jElapsedRealtime;
            c1671Qb1.V = 1;
        } while (R03.b(100L, c1671Qb1) != xu);
        return xu;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0223 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0224 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x0273 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0274 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object s(C7954tb1 c7954tb1, String str, InterfaceC4174fU interfaceC4174fU) {
        C1775Rb1 c1775Rb1;
        C2191Vb1 c2191Vb1;
        C2191Vb1 c2191Vb2;
        boolean z;
        S72 s72H;
        S72 s72H2;
        if (interfaceC4174fU instanceof C1775Rb1) {
            c1775Rb1 = (C1775Rb1) interfaceC4174fU;
            int i2 = c1775Rb1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1775Rb1.V = i2 - Integer.MIN_VALUE;
            } else {
                c1775Rb1 = new C1775Rb1(this, interfaceC4174fU);
            }
        } else {
            c1775Rb1 = new C1775Rb1(this, interfaceC4174fU);
        }
        Object obj = c1775Rb1.T;
        XU xu = XU.O;
        int i3 = c1775Rb1.V;
        UG2 ug2 = UG2.a;
        switch (i3) {
            case 0:
                Gg3.i(obj);
                boolean zB = AbstractC2894ag3.b(str, "on");
                String str2 = c7954tb1.a;
                int iHashCode = str2.hashCode();
                Context context = this.a;
                switch (iHashCode) {
                    case -2129824986:
                        if (str2.equals("floating_orb")) {
                            S72 s72H3 = h();
                            c1775Rb1.V = 7;
                            return Ue3.b(C3809e62.a(S72.g, s72H3.a), new C3547d72(zB, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -2101543925:
                        if (str2.equals("echo_guard")) {
                            S72 s72H4 = h();
                            c1775Rb1.V = 9;
                            return s72H4.J(zB, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -2076339863:
                        if (str2.equals("battery_saver_wake_word")) {
                            Ke3.d(context, "keep_wake_word", zB);
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -1613589672:
                        if (str2.equals("language")) {
                            S72 s72H5 = h();
                            c1775Rb1.V = 2;
                            return s72H5.M(str, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -1187705900:
                        if (str2.equals("auto_unlock")) {
                            try {
                                context.getApplicationContext().getSharedPreferences("maya_lock", 0).edit().putBoolean("auto_unlock", zB).apply();
                                break;
                            } catch (Throwable unused) {
                            }
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -1186110119:
                        if (str2.equals("auto_update")) {
                            try {
                                context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).edit().putBoolean("auto_download", zB).apply();
                                break;
                            } catch (Throwable unused2) {
                            }
                            if (zB) {
                                AbstractC5030if3.f(this.d, null, 0, new C1879Sb1(this, null), 3);
                            }
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -1037596717:
                        if (str2.equals("text_size")) {
                            AX ax = AbstractC5651l00.a;
                            C6946pp0 c6946pp0 = AbstractC8996xU0.a;
                            C2087Ub1 c2087Ub1 = new C2087Ub1(this, str, null);
                            c1775Rb1.V = 16;
                            return AbstractC5030if3.h(c6946pp0, c2087Ub1, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -870907421:
                        if (str2.equals("battery_saver")) {
                            Ke3.d(context, "enabled", zB);
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -681739346:
                        if (str2.equals("default_persona")) {
                            S72 s72H6 = h();
                            c1775Rb1.V = 3;
                            return Ue3.b(C3809e62.a(S72.g, s72H6.a), new Z62(str, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -450947798:
                        if (str2.equals("call_announce")) {
                            S72 s72H7 = h();
                            c1775Rb1.V = 5;
                            return Ue3.b(C3809e62.a(S72.g, s72H7.a), new T62(zB, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -328926129:
                        if (str2.equals("memory_auto_save")) {
                            S72 s72H8 = h();
                            c1775Rb1.V = 6;
                            return s72H8.O(zB, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -209667601:
                        if (str2.equals("voice_engine")) {
                            if (!AbstractC2894ag3.b(str, "normal")) {
                                throw new IllegalStateException(("voice_engine " + str + " is Settings-only").toString());
                            }
                            SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                            editorEdit.putBoolean("enabled", false);
                            editorEdit.apply();
                            K7.d.a();
                            S72 s72H9 = h();
                            c1775Rb1.R = this;
                            c1775Rb1.V = 18;
                            if (s72H9.U("", c1775Rb1) == xu) {
                                return xu;
                            }
                            c2191Vb1 = this;
                            s72H2 = c2191Vb1.h();
                            c1775Rb1.R = null;
                            c1775Rb1.V = 19;
                            if (s72H2.I(false, c1775Rb1) == xu) {
                                return xu;
                            }
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case -163871951:
                        if (str2.equals("recording_mode")) {
                            S72 s72H10 = h();
                            c1775Rb1.R = this;
                            c1775Rb1.S = zB;
                            c1775Rb1.V = 10;
                            if (s72H10.J(zB, c1775Rb1) == xu) {
                                return xu;
                            }
                            c2191Vb2 = this;
                            z = zB;
                            s72H = c2191Vb2.h();
                            c1775Rb1.R = null;
                            c1775Rb1.V = 11;
                            if (Ue3.b(C3809e62.a(S72.g, s72H.a), new I62(z, null), c1775Rb1) == xu) {
                                return xu;
                            }
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 110327241:
                        if (str2.equals("theme")) {
                            AX ax2 = AbstractC5651l00.a;
                            C6946pp0 c6946pp1 = AbstractC8996xU0.a;
                            C1983Tb1 c1983Tb1 = new C1983Tb1(this, str, null);
                            c1775Rb1.V = 15;
                            return AbstractC5030if3.h(c6946pp1, c1983Tb1, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 112386354:
                        if (str2.equals("voice")) {
                            S72 s72H11 = h();
                            EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) this.b.a();
                            c1775Rb1.V = 1;
                            return Ue3.b(C3809e62.a(S72.g, s72H11.a), new L72(enumC4104fC1, str, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 224120527:
                        if (str2.equals("edge_glow")) {
                            S72 s72H12 = h();
                            c1775Rb1.V = 8;
                            return Ue3.b(C3809e62.a(S72.g, s72H12.a), new C3012b72(zB, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 253745996:
                        if (str2.equals("assistant_name")) {
                            S72 s72H13 = h();
                            c1775Rb1.V = 4;
                            return s72H13.H(str, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 353190686:
                        if (str2.equals("call_speaker")) {
                            C0402Dw c0402Dw = C0402Dw.a;
                            C0402Dw.m(context, zB);
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 550695807:
                        if (str2.equals("typing_speed")) {
                            S72 s72H14 = h();
                            c1775Rb1.V = 14;
                            return Ue3.b(C3809e62.a(S72.g, s72H14.a), new D72(str, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 757362655:
                        if (str2.equals("conversation_mode")) {
                            if (zB) {
                                throw new IllegalStateException("conversation_mode on is Settings-only".toString());
                            }
                            S72 s72H15 = h();
                            c1775Rb1.V = 17;
                            return s72H15.I(false, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 1092346768:
                        if (str2.equals("realistic_typing")) {
                            S72 s72H16 = h();
                            c1775Rb1.V = 13;
                            return Ue3.b(C3809e62.a(S72.g, s72H16.a), new C9439z72(zB, null), c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 1094361717:
                        if (str2.equals("start_on_boot")) {
                            S72 s72H17 = h();
                            c1775Rb1.V = 12;
                            return s72H17.Q(zB, c1775Rb1) == xu ? xu : ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    case 1317356030:
                        if (str2.equals("voice_guardian")) {
                            if (!zB) {
                                throw new IllegalStateException("voice_guardian off is Settings-only".toString());
                            }
                            C9238yN2 c9238yN2 = C9238yN2.a;
                            C9238yN2.k0(true);
                            return ug2;
                        }
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                    default:
                        throw new IllegalStateException(("no writer for " + c7954tb1.a).toString());
                }
            case 1:
                Gg3.i(obj);
            case 2:
                Gg3.i(obj);
            case 3:
                Gg3.i(obj);
            case 4:
                Gg3.i(obj);
            case 5:
                Gg3.i(obj);
            case 6:
                Gg3.i(obj);
            case 7:
                Gg3.i(obj);
            case 8:
                Gg3.i(obj);
            case 9:
                Gg3.i(obj);
            case 10:
                z = c1775Rb1.S;
                c2191Vb2 = c1775Rb1.R;
                Gg3.i(obj);
                s72H = c2191Vb2.h();
                c1775Rb1.R = null;
                c1775Rb1.V = 11;
                if (Ue3.b(C3809e62.a(S72.g, s72H.a), new I62(z, null), c1775Rb1) == xu) {
                    return xu;
                }
                return ug2;
            case 11:
                Gg3.i(obj);
                return ug2;
            case 12:
                Gg3.i(obj);
            case TYPE_UINT32_VALUE:
                Gg3.i(obj);
            case TYPE_ENUM_VALUE:
                Gg3.i(obj);
            case TYPE_SFIXED32_VALUE:
                Gg3.i(obj);
            case 16:
                Gg3.i(obj);
            case TYPE_SINT32_VALUE:
                Gg3.i(obj);
            case TYPE_SINT64_VALUE:
                c2191Vb1 = c1775Rb1.R;
                Gg3.i(obj);
                s72H2 = c2191Vb1.h();
                c1775Rb1.R = null;
                c1775Rb1.V = 19;
                if (s72H2.I(false, c1775Rb1) == xu) {
                    return xu;
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Gg3.i(obj);
                return ug2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
