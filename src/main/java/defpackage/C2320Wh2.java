package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Wh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2320Wh2 implements InterfaceC3035bC2 {
    public final /* synthetic */ int a;
    public final Context b;
    public final C3208br2 c;
    public final List d;

    public C2320Wh2(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = context;
                this.c = new C3208br2(new C4956iO1(this, 19));
                this.d = Collections.singletonList("post_photo_to_social");
                break;
            default:
                this.b = context;
                this.c = new C3208br2(new C4956iO1(this, 18));
                this.d = AbstractC6820pM.i("suggest_story_idea", "schedule_post", "list_scheduled_posts", "cancel_scheduled_post", "set_daily_story");
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public static String f(long j) {
        boolean z;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        if (calendar.get(6) == calendar2.get(6)) {
            z = calendar.get(1) == calendar2.get(1);
        }
        return (z ? "aaj " : "kal ").concat(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12))}, 2)));
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x0204  */
    /* JADX WARN: Code duplicated, block: B:110:0x0205 A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #0 {all -> 0x011b, blocks: (B:41:0x00df, B:45:0x00eb, B:46:0x0103, B:48:0x0109, B:50:0x0117, B:53:0x011e, B:55:0x0124, B:58:0x0130, B:96:0x01d6, B:98:0x01db, B:101:0x01e2, B:102:0x01e6, B:104:0x01ec, B:110:0x0205, B:61:0x013f, B:64:0x014b, B:78:0x0185, B:94:0x01d0, B:81:0x019e, B:82:0x01a4, B:84:0x01aa, B:86:0x01ba, B:89:0x01c2, B:90:0x01c6, B:67:0x015f, B:68:0x0165, B:70:0x016b, B:72:0x0179, B:75:0x017e, B:76:0x0182), top: B:316:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:158:0x0315  */
    /* JADX WARN: Code duplicated, block: B:160:0x031b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0330  */
    /* JADX WARN: Code duplicated, block: B:163:0x0334  */
    /* JADX WARN: Code duplicated, block: B:164:0x0341  */
    /* JADX WARN: Code duplicated, block: B:166:0x0345  */
    /* JADX WARN: Code duplicated, block: B:167:0x0352  */
    /* JADX WARN: Code duplicated, block: B:169:0x0356  */
    /* JADX WARN: Code duplicated, block: B:170:0x0363  */
    /* JADX WARN: Code duplicated, block: B:172:0x0367  */
    /* JADX WARN: Code duplicated, block: B:179:0x0396  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:189:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:195:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:317:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:? A[LOOP:1: B:180:0x039a->B:328:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:? A[LOOP:2: B:193:0x03c5->B:331:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        String str2;
        String str3;
        C4777hi2 c4777hi2;
        Object next;
        int i;
        Object obj;
        int i2;
        C6178my0 c6178my0;
        C6178my0 c6178my0A;
        Uri uriD;
        String str4;
        Uri uri;
        C2320Wh2 c2320Wh2;
        List<AbstractC6651oi2> list;
        String strH;
        C2320Wh2 c2320Wh3;
        List list2;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        AbstractC6651oi2 abstractC6651oi2;
        String string;
        TS2 ts2;
        JSONObject jSONObject2 = jSONObject;
        int i3 = 0;
        z = false;
        boolean z = false;
        int i4 = 0;
        switch (this.a) {
            case 0:
                int iHashCode = str.hashCode();
                String str5 = "";
                Context context = this.b;
                String str6 = "success";
                String str7 = "message";
                switch (iHashCode) {
                    case -243813344:
                        str2 = "success";
                        str3 = "message";
                        if (str.equals("list_scheduled_posts")) {
                            List listC = e().c();
                            if (listC.isEmpty()) {
                                return AbstractC0094Ax.r(str2, str3, "Koi post schedule nahi hai.", true);
                            }
                            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listC, 10));
                            for (Object obj2 : listC) {
                                int i5 = i3 + 1;
                                if (i3 < 0) {
                                    AbstractC6820pM.q();
                                    throw null;
                                }
                                C2424Xh2 c2424Xh2 = (C2424Xh2) obj2;
                                arrayList2.add(i5 + ". " + f(c2424Xh2.b) + " — " + c2424Xh2.c + " " + c2424Xh2.d);
                                i3 = i5;
                            }
                            return AbstractC0094Ax.r(str2, str3, "Ye pending hain: ".concat(AbstractC6552oM.Q(arrayList2, "; ", null, null, null, 62)), true);
                        }
                        return AbstractC0094Ax.r(str2, str3, "Unknown tool: ".concat(str), false);
                    case 1677706568:
                        if (str.equals("schedule_post")) {
                            Long lE = C2903ai2.e(0L, 6, AbstractC5868ln2.s0(jSONObject2.optString("when")).toString());
                            if (lE == null) {
                                return AbstractC0094Ax.r("success", "message", "Time samajh nahi aaya — jaise 'kal subah 9 baje' bolo.", false);
                            }
                            long jLongValue = lE.longValue();
                            String strJ = AbstractC0094Ax.j("prompt", jSONObject2);
                            if (AbstractC8011tn2.o(strJ)) {
                                C6178my0 c6178my0A2 = C6446ny0.a.a();
                                String str8 = c6178my0A2 != null ? c6178my0A2.a : null;
                                if (str8 != null) {
                                    str5 = str8;
                                }
                            }
                            if (AbstractC8011tn2.o(strJ) && AbstractC8011tn2.o(str5)) {
                                return AbstractC0094Ax.r("success", "message", "Kaunsi photo? Ya to abhi ek banwa lo, ya bata do kaisi banani hai.", false);
                            }
                            GD0 gd0 = EnumC2778aF1.Q;
                            String strOptString = jSONObject2.optString("platform");
                            gd0.getClass();
                            List listT = GD0.t(strOptString);
                            String lowerCase = jSONObject2.optString("destination").toLowerCase(Locale.ROOT);
                            int i6 = (AbstractC5868ln2.x(lowerCase, "story", false) || AbstractC5868ln2.x(lowerCase, "stories", false) || AbstractC5868ln2.x(lowerCase, "status", false)) ? 1 : 2;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Iterator it3 = listT.iterator();
                            while (it3.hasNext()) {
                                Object next2 = it3.next();
                                int i7 = i4 + 1;
                                if (i4 < 0) {
                                    AbstractC6820pM.q();
                                    throw null;
                                }
                                C2528Yh2 c2528Yh2E = e();
                                c2528Yh2E.e(AbstractC6552oM.d0(new C2424Xh2(jCurrentTimeMillis + ((long) i4), jLongValue, ((EnumC2778aF1) next2).name().toLowerCase(Locale.ROOT), NK.c(i6), str5, strJ, AbstractC0094Ax.j("caption", jSONObject2)), c2528Yh2E.c()));
                                it3 = it3;
                                i4 = i7;
                                str6 = str6;
                                str7 = str7;
                            }
                            Z03.j(context);
                            StringBuilder sbN = AbstractC0094Ax.n("Set kar diya — ", f(jLongValue), " pe ", AbstractC6552oM.Q(listT, " aur ", null, null, C0653Gg2.V, 30), " ");
                            sbN.append(NK.c(i6));
                            sbN.append(" ke liye taiyaar kar dungi aur tumhe bata dungi. Post tum ek line bol ke karwa dena, kyunki us waqt phone lock hoga.");
                            return AbstractC0094Ax.r(str6, str7, sbN.toString(), true);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC0094Ax.r(str2, str3, "Unknown tool: ".concat(str), false);
                    case 1810635676:
                        if (str.equals("suggest_story_idea")) {
                            return g(jSONObject2, interfaceC4174fU);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC0094Ax.r(str2, str3, "Unknown tool: ".concat(str), false);
                    case 1846549234:
                        if (str.equals("set_daily_story")) {
                            boolean zOptBoolean = jSONObject2.optBoolean("enabled", true);
                            e().a.edit().putBoolean("daily_on", zOptBoolean).apply();
                            String string2 = AbstractC5868ln2.s0(jSONObject2.optString("time")).toString();
                            if (!AbstractC8011tn2.o(string2)) {
                                StringBuilder sb = new StringBuilder();
                                int length = string2.length();
                                for (int i8 = 0; i8 < length; i8++) {
                                    char cCharAt = string2.charAt(i8);
                                    if (Character.isDigit(cCharAt) || cCharAt == ':') {
                                        sb.append(cCharAt);
                                    }
                                }
                                C2632Zh2 c2632Zh2D = Y03.d(sb.toString());
                                if (c2632Zh2D != null) {
                                    e().a.edit().putInt("daily_hour", c2632Zh2D.a).putInt("daily_min", c2632Zh2D.b).apply();
                                }
                            }
                            if (jSONObject2.has("auto_post")) {
                                if (!jSONObject2.optBoolean("auto_post")) {
                                    AbstractC6494o8.p(e().a, "daily_auto", false);
                                    str5 = " Ab main khud post nahi karungi, sirf bata dungi.";
                                } else if (!e().a.getBoolean("daily_auto", false)) {
                                    str5 = " Khud post karne wala option Settings → Social media me on karna padega — bolke nahi ho sakta.";
                                }
                            }
                            Z03.j(context);
                            if (zOptBoolean) {
                                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(e().a.getBoolean("daily_auto", false) ? AbstractC6079mb1.e("Roz ", e().b().a(), " pe naya quote poster bana ke khud daal dungi.") : AbstractC6079mb1.e("Roz ", e().b().a(), " pe naya quote poster bana ke rakh dungi aur bata dungi — tum bas 'daal do' bol dena."), str5), true);
                            }
                            return AbstractC0094Ax.r("success", "message", "Daily story band kar di.".concat(str5), true);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC0094Ax.r(str2, str3, "Unknown tool: ".concat(str), false);
                    case 2141598039:
                        if (str.equals("cancel_scheduled_post")) {
                            String lowerCase2 = AbstractC0094Ax.j("which", jSONObject2).toLowerCase(Locale.ROOT);
                            List listC2 = e().c();
                            if (listC2.isEmpty()) {
                                return AbstractC0094Ax.r("success", "message", "Kuch schedule kiya hi nahi hai.", true);
                            }
                            if (lowerCase2.equals("all") || lowerCase2.equals("sab")) {
                                e().e(Q50.O);
                                Z03.j(context);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("success", true);
                                jSONObject3.put("message", "Saare scheduled posts hata diye.");
                                return jSONObject3;
                            }
                            Integer numJ = AbstractC7743sn2.j(10, lowerCase2);
                            C2424Xh2 c2424Xh3 = (C2424Xh2) AbstractC6552oM.L(numJ != null ? numJ.intValue() - 1 : 0, listC2);
                            if (c2424Xh3 == null) {
                                return AbstractC0094Ax.r("success", "message", "Us number ka koi post nahi hai — list dekh lo.", false);
                            }
                            e().d(c2424Xh3.a);
                            Z03.j(context);
                            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(f(c2424Xh3.b), " wala post cancel kar diya."), true);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC0094Ax.r(str2, str3, "Unknown tool: ".concat(str), false);
                    default:
                        str2 = "success";
                        str3 = "message";
                        return AbstractC0094Ax.r(str2, str3, "Unknown tool: ".concat(str), false);
                }
            default:
                if (interfaceC4174fU instanceof C4777hi2) {
                    c4777hi2 = (C4777hi2) interfaceC4174fU;
                    int i9 = c4777hi2.W;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c4777hi2.W = i9 - Integer.MIN_VALUE;
                    } else {
                        c4777hi2 = new C4777hi2(this, interfaceC4174fU);
                    }
                } else {
                    c4777hi2 = new C4777hi2(this, interfaceC4174fU);
                }
                Object objF = c4777hi2.U;
                XU xu = XU.O;
                int i10 = c4777hi2.W;
                if (i10 != 0) {
                    if (i10 == 1) {
                        uri = c4777hi2.T;
                        jSONObject2 = (JSONObject) c4777hi2.S;
                        c2320Wh2 = c4777hi2.R;
                        Gg3.i(objF);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) c4777hi2.S;
                        c2320Wh3 = c4777hi2.R;
                        Gg3.i(objF);
                    }
                    ts2 = (TS2) objF;
                    if (ts2 instanceof SS2) {
                        strH = "WhatsApp status: laga diya.";
                    } else {
                        if (ts2 instanceof RS2) {
                            throw new C6288nN();
                        }
                        strH = AbstractC1329Mu.h("WhatsApp status: ", ((RS2) ts2).a);
                    }
                    list = list2;
                    c2320Wh2 = c2320Wh3;
                    arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                    for (AbstractC6651oi2 abstractC6651oi3 : list) {
                        c2320Wh2.getClass();
                        if (abstractC6651oi3 instanceof C6115mi2) {
                            if (((C6115mi2) abstractC6651oi3).b) {
                                string = AbstractC3708dj.j(abstractC6651oi3.a.a(), " pe daal diya — screen dekh ke confirm kar liya.");
                            } else {
                                string = AbstractC3708dj.j(abstractC6651oi3.a.a(), " pe daal diya lag raha hai, par screen dekh ke pakka nahi kar payi — ek baar app me dekh lena.");
                            }
                        } else if (abstractC6651oi3 instanceof C5847li2) {
                            string = NK.h(AbstractC6079mb1.i(abstractC6651oi3.a.a(), ": "), ((C5847li2) abstractC6651oi3).b, " (maine post NAHI kiya).");
                        } else if (abstractC6651oi3 instanceof C5044ii2) {
                            string = AbstractC3708dj.j(abstractC6651oi3.a.a.P, " phone me hai hi nahi.");
                        } else if (abstractC6651oi3 instanceof C5579ki2) {
                            string = AbstractC3708dj.j(abstractC6651oi3.a.a(), ": app khuli hi nahi — net slow ho sakta hai, dobara bolo.");
                        } else if (abstractC6651oi3 instanceof C6383ni2) {
                            string = AbstractC3708dj.j(abstractC6651oi3.a.a(), ": share daba to diya par confirm nahi hua. App me khud dekh lo — main dobara nahi dabaungi, warna do baar post ho jayega.");
                        } else {
                            if (abstractC6651oi3 instanceof C5311ji2) {
                                throw new C6288nN();
                            }
                            StringBuilder sbI = AbstractC6079mb1.i(abstractC6651oi3.a.a(), ": ");
                            sbI.append(((C5311ji2) abstractC6651oi3).b);
                            string = sbI.toString();
                        }
                        arrayList.add(string);
                    }
                    ArrayList arrayListC0 = AbstractC6552oM.c0(AbstractC6820pM.j(strH), arrayList);
                    if (list.isEmpty()) {
                        it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                abstractC6651oi2 = (AbstractC6651oi2) it2.next();
                                abstractC6651oi2.getClass();
                                if (abstractC6651oi2 instanceof C6115mi2) {
                                }
                            } else if (strH == null) {
                                if (!list.isEmpty()) {
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                                        }
                                    }
                                }
                            } else if (!list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                                    }
                                }
                            }
                            z = true;
                        }
                    } else if (strH == null && AbstractC8011tn2.l(strH, "laga diya.", false)) {
                        z = true;
                    } else if (!list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                                z = true;
                            }
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(arrayListC0, " ", null, null, null, 62), z);
                }
                Gg3.i(objF);
                if (!AbstractC2894ag3.b(str, "post_photo_to_social")) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                }
                GD0 gd1 = EnumC2778aF1.Q;
                String strOptString2 = jSONObject2.optString("platform");
                gd1.getClass();
                List<EnumC2778aF1> listT2 = GD0.t(strOptString2);
                String strOptString3 = jSONObject2.optString("destination");
                Locale locale = Locale.ROOT;
                String lowerCase3 = strOptString3.toLowerCase(locale);
                int i11 = (AbstractC5868ln2.x(lowerCase3, "story", false) || AbstractC5868ln2.x(lowerCase3, "stories", false) || AbstractC5868ln2.x(lowerCase3, "status", false)) ? 1 : 2;
                String strJ2 = AbstractC0094Ax.j("caption", jSONObject2);
                String strJ3 = AbstractC0094Ax.j("image", jSONObject2);
                if (AbstractC8011tn2.u(strJ3, "content://", false)) {
                    uriD = Uri.parse(strJ3);
                } else if (AbstractC8011tn2.u(strJ3, "/", false)) {
                    uriD = d(strJ3);
                } else {
                    if (AbstractC8011tn2.o(strJ3)) {
                        c6178my0A = C6446ny0.a.a();
                    } else {
                        synchronized (C6446ny0.a) {
                            try {
                                if (C6446ny0.b.isEmpty()) {
                                    c6178my0A = null;
                                } else {
                                    List listH = new LQ1("\\W+").h(0, strJ3.toLowerCase(locale));
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj3 : listH) {
                                        if (((String) obj3).length() > 2) {
                                            arrayList3.add(obj3);
                                        }
                                    }
                                    if (arrayList3.isEmpty()) {
                                        c6178my0 = (C6178my0) C6446ny0.b.first();
                                    } else {
                                        Iterator it4 = C6446ny0.b.iterator();
                                        if (it4.hasNext()) {
                                            next = it4.next();
                                            if (it4.hasNext()) {
                                                String lowerCase4 = ((C6178my0) next).b.toLowerCase(Locale.ROOT);
                                                if (arrayList3.isEmpty()) {
                                                    i = 0;
                                                } else {
                                                    Iterator it5 = arrayList3.iterator();
                                                    i = 0;
                                                    while (it5.hasNext()) {
                                                        if (AbstractC5868ln2.x(lowerCase4, (String) it5.next(), false) && (i = i + 1) < 0) {
                                                            AbstractC6820pM.p();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                                int i12 = i;
                                                do {
                                                    Object next3 = it4.next();
                                                    String lowerCase5 = ((C6178my0) next3).b.toLowerCase(Locale.ROOT);
                                                    if (arrayList3.isEmpty()) {
                                                        obj = next3;
                                                        i2 = 0;
                                                    } else {
                                                        Iterator it6 = arrayList3.iterator();
                                                        int i13 = 0;
                                                        while (it6.hasNext()) {
                                                            Object obj4 = next3;
                                                            if (AbstractC5868ln2.x(lowerCase5, (String) it6.next(), false) && (i13 = i13 + 1) < 0) {
                                                                AbstractC6820pM.p();
                                                                throw null;
                                                            }
                                                            next3 = obj4;
                                                        }
                                                        obj = next3;
                                                        i2 = i13;
                                                    }
                                                    if (i12 < i2) {
                                                        next = obj;
                                                        i12 = i2;
                                                    }
                                                } while (it4.hasNext());
                                            }
                                        } else {
                                            next = null;
                                        }
                                        c6178my0 = (C6178my0) next;
                                        if (c6178my0 == null) {
                                            c6178my0 = (C6178my0) C6446ny0.b.first();
                                        } else {
                                            if (!arrayList3.isEmpty()) {
                                                Iterator it7 = arrayList3.iterator();
                                                do {
                                                    if (it7.hasNext()) {
                                                    }
                                                    if (c6178my0 == null) {
                                                        c6178my0 = (C6178my0) C6446ny0.b.first();
                                                    }
                                                } while (!AbstractC5868ln2.x(c6178my0.b.toLowerCase(Locale.ROOT), (String) it7.next(), false));
                                                if (c6178my0 == null) {
                                                    c6178my0 = (C6178my0) C6446ny0.b.first();
                                                }
                                            }
                                            c6178my0 = null;
                                            if (c6178my0 == null) {
                                                c6178my0 = (C6178my0) C6446ny0.b.first();
                                            }
                                        }
                                    }
                                    c6178my0A = c6178my0;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    uriD = (c6178my0A == null || (str4 = c6178my0A.a) == null) ? null : AbstractC8011tn2.u(str4, "content://", false) ? Uri.parse(str4) : d(str4);
                }
                if (uriD == null) {
                    return AbstractC0094Ax.r("success", "message", "Kaunsi photo? Abhi maine koi banayi nahi hai — pehle banwa lo, ya gallery wali ka naam batao.", false);
                }
                ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listT2, 10));
                for (EnumC2778aF1 enumC2778aF1 : listT2) {
                    List list3 = C3973ei2.j;
                    arrayList4.add(AbstractC3518d13.d(enumC2778aF1, i11));
                }
                C9062xi2 c9062xi2 = (C9062xi2) this.c.getValue();
                c4777hi2.R = this;
                c4777hi2.S = jSONObject2;
                c4777hi2.T = uriD;
                c4777hi2.W = 1;
                objF = c9062xi2.f(uriD, arrayList4, strJ2, c4777hi2);
                if (objF == xu) {
                    return xu;
                }
                uri = uriD;
                c2320Wh2 = this;
                list = (List) objF;
                Set set = AbstractC1820Rm2.a;
                if (AbstractC1820Rm2.a(jSONObject2.optString("platform")).contains(EnumC1612Pm2.Q)) {
                    ET2 et2 = new ET2(c2320Wh2.b);
                    c4777hi2.R = c2320Wh2;
                    c4777hi2.S = list;
                    c4777hi2.T = null;
                    c4777hi2.W = 2;
                    Object objF2 = et2.F(uri, "image/jpeg", c4777hi2);
                    if (objF2 == xu) {
                        return xu;
                    }
                    c2320Wh3 = c2320Wh2;
                    objF = objF2;
                    list2 = list;
                    ts2 = (TS2) objF;
                    if (ts2 instanceof SS2) {
                        strH = "WhatsApp status: laga diya.";
                    } else {
                        if (ts2 instanceof RS2) {
                            throw new C6288nN();
                        }
                        strH = AbstractC1329Mu.h("WhatsApp status: ", ((RS2) ts2).a);
                    }
                    list = list2;
                    c2320Wh2 = c2320Wh3;
                } else {
                    strH = null;
                }
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                while (r2.hasNext()) {
                    c2320Wh2.getClass();
                    if (abstractC6651oi3 instanceof C6115mi2) {
                        if (((C6115mi2) abstractC6651oi3).b) {
                            string = AbstractC3708dj.j(abstractC6651oi3.a.a(), " pe daal diya — screen dekh ke confirm kar liya.");
                        } else {
                            string = AbstractC3708dj.j(abstractC6651oi3.a.a(), " pe daal diya lag raha hai, par screen dekh ke pakka nahi kar payi — ek baar app me dekh lena.");
                        }
                    } else if (abstractC6651oi3 instanceof C5847li2) {
                        string = NK.h(AbstractC6079mb1.i(abstractC6651oi3.a.a(), ": "), ((C5847li2) abstractC6651oi3).b, " (maine post NAHI kiya).");
                    } else if (abstractC6651oi3 instanceof C5044ii2) {
                        string = AbstractC3708dj.j(abstractC6651oi3.a.a.P, " phone me hai hi nahi.");
                    } else if (abstractC6651oi3 instanceof C5579ki2) {
                        string = AbstractC3708dj.j(abstractC6651oi3.a.a(), ": app khuli hi nahi — net slow ho sakta hai, dobara bolo.");
                    } else if (abstractC6651oi3 instanceof C6383ni2) {
                        string = AbstractC3708dj.j(abstractC6651oi3.a.a(), ": share daba to diya par confirm nahi hua. App me khud dekh lo — main dobara nahi dabaungi, warna do baar post ho jayega.");
                    } else {
                        if (abstractC6651oi3 instanceof C5311ji2) {
                            throw new C6288nN();
                        }
                        StringBuilder sbI2 = AbstractC6079mb1.i(abstractC6651oi3.a.a(), ": ");
                        sbI2.append(((C5311ji2) abstractC6651oi3).b);
                        string = sbI2.toString();
                    }
                    arrayList.add(string);
                }
                ArrayList arrayListC1 = AbstractC6552oM.c0(AbstractC6820pM.j(strH), arrayList);
                if (list.isEmpty()) {
                    it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            abstractC6651oi2 = (AbstractC6651oi2) it2.next();
                            abstractC6651oi2.getClass();
                            if (abstractC6651oi2 instanceof C6115mi2) {
                            }
                        } else if (strH == null) {
                            if (!list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                                    }
                                }
                            }
                        } else if (!list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                                }
                            }
                        }
                        z = true;
                    }
                } else if (strH == null) {
                    if (!list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                                z = true;
                            }
                        }
                    }
                } else if (!list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (((AbstractC6651oi2) it.next()) instanceof C5847li2) {
                            z = true;
                        }
                    }
                }
                return AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(arrayListC1, " ", null, null, null, 62), z);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                return AbstractC6820pM.i(C7854tC2.a("suggest_story_idea"), C7854tC2.a("schedule_post"), C7854tC2.a("list_scheduled_posts"), C7854tC2.a("cancel_scheduled_post"), C7854tC2.a("set_daily_story"));
            default:
                return Collections.singletonList(C7854tC2.a("post_photo_to_social"));
        }
    }

    public Uri d(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            Context context = this.b;
            return FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
        } catch (Exception unused) {
            return null;
        }
    }

    public C2528Yh2 e() {
        return (C2528Yh2) this.c.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x020e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0215  */
    /* JADX WARN: Code duplicated, block: B:91:0x0218  */
    /* JADX WARN: Code duplicated, block: B:94:0x0220  */
    /* JADX WARN: Code duplicated, block: B:95:0x0223  */
    /* JADX WARN: Code duplicated, block: B:97:0x024d  */
    public Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C2216Vh2 c2216Vh2;
        C2320Wh2 c2320Wh2;
        JSONObject jSONObject2;
        String str;
        String str2;
        String str3;
        String str4;
        Object nu1;
        Q50 q50;
        boolean z;
        Object obj;
        C1696Qh2 c1696Qh2B;
        String strOptString;
        String str5;
        String str6;
        if (interfaceC4174fU instanceof C2216Vh2) {
            c2216Vh2 = (C2216Vh2) interfaceC4174fU;
            int i = c2216Vh2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2216Vh2.V = i - Integer.MIN_VALUE;
            } else {
                c2216Vh2 = new C2216Vh2(this, interfaceC4174fU);
            }
        } else {
            c2216Vh2 = new C2216Vh2(this, interfaceC4174fU);
        }
        Object objC = c2216Vh2.T;
        XU xu = XU.O;
        int i2 = c2216Vh2.V;
        if (i2 == 0) {
            Gg3.i(objC);
            Rg3 rg3 = Rg3.R;
            c2216Vh2.R = this;
            c2216Vh2.S = jSONObject;
            c2216Vh2.V = 1;
            objC = rg3.C(c2216Vh2, this.b, false);
            if (objC == xu) {
                return xu;
            }
            c2320Wh2 = this;
            jSONObject2 = jSONObject;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject2 = c2216Vh2.S;
            c2320Wh2 = c2216Vh2.R;
            Gg3.i(objC);
        }
        C5625ku c5625ku = (C5625ku) objC;
        String str7 = " (";
        String str8 = "";
        String str9 = "message";
        if (c5625ku != null) {
            int iA = C2903ai2.a();
            C1696Qh2 c1696Qh2F = AbstractC6637of3.f(c5625ku, iA);
            List listC = c5625ku.c();
            String str10 = (String) listC.get(Math.floorMod(iA, listC.size()));
            boolean zEquals = AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption");
            String str11 = c5625ku.b;
            if (!zEquals) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Business: ", str11, ". Aaj ka pillar: ", str10, " ("), c1696Qh2F.b, "). Quote brief: ", C1800Rh2.a(c1696Qh2F), " Ye line likh ke generate_quote_image ko size=instagram_story ke saath do."), true);
            }
            String strOptString2 = jSONObject2.optString("platform");
            if (AbstractC8011tn2.o(strOptString2)) {
                strOptString2 = "instagram";
            }
            String str12 = strOptString2.equalsIgnoreCase("facebook") ? "3 to 5" : "6 to 10";
            String str13 = c5625ku.h;
            if (AbstractC8011tn2.o(str13)) {
                str13 = "warm, natural";
            }
            String str14 = c5625ku.c;
            String strConcat = AbstractC8011tn2.o(str14) ? "" : ", a ".concat(str14);
            String str15 = c5625ku.d;
            String strConcat2 = AbstractC8011tn2.o(str15) ? "" : " in ".concat(str15);
            if (AbstractC8011tn2.o("")) {
                if (AbstractC8011tn2.o(str14)) {
                    str14 = "the business";
                }
                str8 = str14;
            }
            String strB = c5625ku.b();
            StringBuilder sb = new StringBuilder("Write ONE ");
            sb.append((Object) str13);
            sb.append(" caption for a ");
            sb.append(strOptString2);
            sb.append(" post by ");
            AbstractC0707Gu0.p(sb, str11, strConcat, strConcat2, ". Subject: ");
            sb.append((Object) str8);
            sb.append(". Language: ");
            sb.append(strB);
            sb.append(", Roman script. 2-4 short lines, then ");
            String strH = NK.h(sb, str12, " relevant hashtags on the next line. No quotation marks. Do not invent prices, offers or guarantees. Never mention that this was written by an AI.");
            StringBuilder sbN = AbstractC0094Ax.n("Business: ", str11, ". Aaj ka pillar: ", str10, ". Caption brief: ");
            sbN.append(strH);
            return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
        }
        try {
            str = " Ye line likh ke generate_quote_image ko size=instagram_story ke saath do.";
            try {
                ArrayList arrayListV = C6630oe1.r.f(c2320Wh2.b).v();
                str2 = "). Quote brief: ";
                try {
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListV, 10));
                    Iterator it = arrayListV.iterator();
                    while (it.hasNext()) {
                        C3952ee1 c3952ee1 = (C3952ee1) it.next();
                        Iterator it2 = it;
                        str3 = str7;
                        try {
                            str4 = str9;
                            try {
                                arrayList.add(new C1592Ph2(c3952ee1.b, c3952ee1.f, c3952ee1.c));
                                it = it2;
                                str7 = str3;
                                str9 = str4;
                            } catch (Throwable th) {
                                th = th;
                                nu1 = new NU1(th);
                                q50 = Q50.O;
                                z = nu1 instanceof NU1;
                                obj = nu1;
                                if (z) {
                                    obj = q50;
                                }
                                Set set = C1800Rh2.a;
                                c1696Qh2B = C1800Rh2.b(C2903ai2.a(), (List) obj);
                                if (!AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                                    return AbstractC0094Ax.r("success", str4, AbstractC1329Mu.j(AbstractC2868ab2.b("Aaj ka subject: ", c1696Qh2B.a, str3), c1696Qh2B.b, str2, C1800Rh2.a(c1696Qh2B), str), true);
                                }
                                strOptString = jSONObject2.optString("platform");
                                if (AbstractC8011tn2.o(strOptString)) {
                                    strOptString = "instagram";
                                }
                                String str16 = c1696Qh2B.a;
                                String string = c2320Wh2.e().a.getString("caption_tone", "");
                                str8 = string != null ? string : "";
                                if (strOptString.equalsIgnoreCase("facebook")) {
                                    str5 = "3 to 5";
                                } else {
                                    str5 = "6 to 10";
                                }
                                if (AbstractC8011tn2.o(str8)) {
                                    str6 = "warm, natural";
                                } else {
                                    str6 = str8;
                                }
                                StringBuilder sb2 = new StringBuilder("Write ONE ");
                                sb2.append((Object) str6);
                                sb2.append(" caption for a ");
                                sb2.append(strOptString);
                                sb2.append(" post. Subject: ");
                                return AbstractC0094Ax.r("success", str4, AbstractC1258Mc0.j("Subject: ", str16, ". Caption brief: ", AbstractC1329Mu.j(sb2, str16, ". Keep the caption to 1-2 short lines, then ", str5, " relevant hashtags on the next line. No quotation marks. Never mention that this was written by an AI.")), true);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            str4 = str9;
                            nu1 = new NU1(th);
                            q50 = Q50.O;
                            z = nu1 instanceof NU1;
                            obj = nu1;
                            if (z) {
                                obj = q50;
                            }
                            Set set2 = C1800Rh2.a;
                            c1696Qh2B = C1800Rh2.b(C2903ai2.a(), (List) obj);
                            if (!AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                                return AbstractC0094Ax.r("success", str4, AbstractC1329Mu.j(AbstractC2868ab2.b("Aaj ka subject: ", c1696Qh2B.a, str3), c1696Qh2B.b, str2, C1800Rh2.a(c1696Qh2B), str), true);
                            }
                            strOptString = jSONObject2.optString("platform");
                            if (AbstractC8011tn2.o(strOptString)) {
                                strOptString = "instagram";
                            }
                            String str17 = c1696Qh2B.a;
                            String string2 = c2320Wh2.e().a.getString("caption_tone", "");
                            if (string2 != null) {
                            }
                            if (strOptString.equalsIgnoreCase("facebook")) {
                                str5 = "3 to 5";
                            } else {
                                str5 = "6 to 10";
                            }
                            if (AbstractC8011tn2.o(str8)) {
                                str6 = "warm, natural";
                            } else {
                                str6 = str8;
                            }
                            StringBuilder sb3 = new StringBuilder("Write ONE ");
                            sb3.append((Object) str6);
                            sb3.append(" caption for a ");
                            sb3.append(strOptString);
                            sb3.append(" post. Subject: ");
                            return AbstractC0094Ax.r("success", str4, AbstractC1258Mc0.j("Subject: ", str17, ". Caption brief: ", AbstractC1329Mu.j(sb3, str17, ". Keep the caption to 1-2 short lines, then ", str5, " relevant hashtags on the next line. No quotation marks. Never mention that this was written by an AI.")), true);
                        }
                    }
                    str3 = str7;
                    str4 = str9;
                    nu1 = arrayList;
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str7;
                    str4 = str9;
                    nu1 = new NU1(th);
                    q50 = Q50.O;
                    z = nu1 instanceof NU1;
                    obj = nu1;
                    if (z) {
                        obj = q50;
                    }
                    Set set3 = C1800Rh2.a;
                    c1696Qh2B = C1800Rh2.b(C2903ai2.a(), (List) obj);
                    if (!AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                        return AbstractC0094Ax.r("success", str4, AbstractC1329Mu.j(AbstractC2868ab2.b("Aaj ka subject: ", c1696Qh2B.a, str3), c1696Qh2B.b, str2, C1800Rh2.a(c1696Qh2B), str), true);
                    }
                    strOptString = jSONObject2.optString("platform");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = "instagram";
                    }
                    String str18 = c1696Qh2B.a;
                    String string3 = c2320Wh2.e().a.getString("caption_tone", "");
                    if (string3 != null) {
                    }
                    if (strOptString.equalsIgnoreCase("facebook")) {
                        str5 = "3 to 5";
                    } else {
                        str5 = "6 to 10";
                    }
                    if (AbstractC8011tn2.o(str8)) {
                        str6 = "warm, natural";
                    } else {
                        str6 = str8;
                    }
                    StringBuilder sb4 = new StringBuilder("Write ONE ");
                    sb4.append((Object) str6);
                    sb4.append(" caption for a ");
                    sb4.append(strOptString);
                    sb4.append(" post. Subject: ");
                    return AbstractC0094Ax.r("success", str4, AbstractC1258Mc0.j("Subject: ", str18, ". Caption brief: ", AbstractC1329Mu.j(sb4, str18, ". Keep the caption to 1-2 short lines, then ", str5, " relevant hashtags on the next line. No quotation marks. Never mention that this was written by an AI.")), true);
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = "). Quote brief: ";
                str3 = str7;
                str4 = str9;
                nu1 = new NU1(th);
                q50 = Q50.O;
                z = nu1 instanceof NU1;
                obj = nu1;
                if (z) {
                    obj = q50;
                }
                Set set4 = C1800Rh2.a;
                c1696Qh2B = C1800Rh2.b(C2903ai2.a(), (List) obj);
                if (!AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                    return AbstractC0094Ax.r("success", str4, AbstractC1329Mu.j(AbstractC2868ab2.b("Aaj ka subject: ", c1696Qh2B.a, str3), c1696Qh2B.b, str2, C1800Rh2.a(c1696Qh2B), str), true);
                }
                strOptString = jSONObject2.optString("platform");
                if (AbstractC8011tn2.o(strOptString)) {
                    strOptString = "instagram";
                }
                String str19 = c1696Qh2B.a;
                String string4 = c2320Wh2.e().a.getString("caption_tone", "");
                if (string4 != null) {
                }
                if (strOptString.equalsIgnoreCase("facebook")) {
                    str5 = "3 to 5";
                } else {
                    str5 = "6 to 10";
                }
                if (AbstractC8011tn2.o(str8)) {
                    str6 = "warm, natural";
                } else {
                    str6 = str8;
                }
                StringBuilder sb5 = new StringBuilder("Write ONE ");
                sb5.append((Object) str6);
                sb5.append(" caption for a ");
                sb5.append(strOptString);
                sb5.append(" post. Subject: ");
                return AbstractC0094Ax.r("success", str4, AbstractC1258Mc0.j("Subject: ", str19, ". Caption brief: ", AbstractC1329Mu.j(sb5, str19, ". Keep the caption to 1-2 short lines, then ", str5, " relevant hashtags on the next line. No quotation marks. Never mention that this was written by an AI.")), true);
            }
        } catch (Throwable th5) {
            th = th5;
            str = " Ye line likh ke generate_quote_image ko size=instagram_story ke saath do.";
        }
        q50 = Q50.O;
        z = nu1 instanceof NU1;
        obj = nu1;
        if (z) {
            obj = q50;
        }
        Set set5 = C1800Rh2.a;
        c1696Qh2B = C1800Rh2.b(C2903ai2.a(), (List) obj);
        if (!AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
            return AbstractC0094Ax.r("success", str4, AbstractC1329Mu.j(AbstractC2868ab2.b("Aaj ka subject: ", c1696Qh2B.a, str3), c1696Qh2B.b, str2, C1800Rh2.a(c1696Qh2B), str), true);
        }
        strOptString = jSONObject2.optString("platform");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = "instagram";
        }
        String str110 = c1696Qh2B.a;
        String string5 = c2320Wh2.e().a.getString("caption_tone", "");
        if (string5 != null) {
        }
        if (strOptString.equalsIgnoreCase("facebook")) {
            str5 = "3 to 5";
        } else {
            str5 = "6 to 10";
        }
        if (AbstractC8011tn2.o(str8)) {
            str6 = "warm, natural";
        } else {
            str6 = str8;
        }
        StringBuilder sb6 = new StringBuilder("Write ONE ");
        sb6.append((Object) str6);
        sb6.append(" caption for a ");
        sb6.append(strOptString);
        sb6.append(" post. Subject: ");
        return AbstractC0094Ax.r("success", str4, AbstractC1258Mc0.j("Subject: ", str110, ". Caption brief: ", AbstractC1329Mu.j(sb6, str110, ". Keep the caption to 1-2 short lines, then ", str5, " relevant hashtags on the next line. No quotation marks. Never mention that this was written by an AI.")), true);
    }
}
