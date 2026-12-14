package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class W7 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ X7 P;
    public final /* synthetic */ C4696hQ1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C5230jQ1 T;
    public final /* synthetic */ SD0 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ JSONObject Z;
    public final /* synthetic */ C4696hQ1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7(X7 x7, C4696hQ1 c4696hQ1, String str, boolean z, C5230jQ1 c5230jQ1, InterfaceC4950iN interfaceC4950iN, boolean z2, boolean z3, boolean z4, int i, JSONObject jSONObject, C4696hQ1 c4696hQ2) {
        super(3);
        this.P = x7;
        this.Q = c4696hQ1;
        this.R = str;
        this.S = z;
        this.T = c5230jQ1;
        this.U = interfaceC4950iN;
        this.V = z2;
        this.W = z3;
        this.X = z4;
        this.Y = i;
        this.Z = jSONObject;
        this.a0 = c4696hQ2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:106:0x02db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:122:0x030f  */
    /* JADX WARN: Code duplicated, block: B:126:0x031e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0320  */
    /* JADX WARN: Code duplicated, block: B:128:0x0322  */
    /* JADX WARN: Code duplicated, block: B:130:0x032a  */
    /* JADX WARN: Code duplicated, block: B:133:0x033a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0340  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:159:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:161:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:165:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:166:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:175:0x0409  */
    /* JADX WARN: Code duplicated, block: B:181:0x041a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0422  */
    /* JADX WARN: Code duplicated, block: B:185:0x042c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0433  */
    /* JADX WARN: Code duplicated, block: B:189:0x043b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0441  */
    /* JADX WARN: Code duplicated, block: B:193:0x0449  */
    /* JADX WARN: Code duplicated, block: B:195:0x044d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0453  */
    /* JADX WARN: Code duplicated, block: B:200:0x045c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0466  */
    /* JADX WARN: Code duplicated, block: B:208:0x0479  */
    /* JADX WARN: Code duplicated, block: B:210:0x0481  */
    /* JADX WARN: Code duplicated, block: B:212:0x0489  */
    /* JADX WARN: Code duplicated, block: B:249:0x054f  */
    /* JADX WARN: Code duplicated, block: B:287:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:289:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:291:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:293:0x0602  */
    /* JADX WARN: Code duplicated, block: B:295:0x0608  */
    /* JADX WARN: Code duplicated, block: B:297:0x060e  */
    /* JADX WARN: Code duplicated, block: B:300:0x0615  */
    /* JADX WARN: Code duplicated, block: B:303:0x061f  */
    /* JADX WARN: Code duplicated, block: B:306:0x062f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x0631 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x0637  */
    /* JADX WARN: Code duplicated, block: B:313:0x0641  */
    /* JADX WARN: Code duplicated, block: B:315:0x066e  */
    /* JADX WARN: Code duplicated, block: B:317:0x0679  */
    /* JADX WARN: Code duplicated, block: B:319:0x0683  */
    /* JADX WARN: Code duplicated, block: B:320:0x0688  */
    /* JADX WARN: Code duplicated, block: B:321:0x068b  */
    /* JADX WARN: Code duplicated, block: B:323:0x0693  */
    /* JADX WARN: Code duplicated, block: B:326:0x0699  */
    /* JADX WARN: Code duplicated, block: B:329:0x06a2 A[LOOP:2: B:324:0x0696->B:329:0x06a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:332:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:333:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:335:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:344:0x0702  */
    /* JADX WARN: Code duplicated, block: B:347:0x0708  */
    /* JADX WARN: Code duplicated, block: B:348:0x070d  */
    /* JADX WARN: Code duplicated, block: B:350:0x0719  */
    /* JADX WARN: Code duplicated, block: B:352:0x0728  */
    /* JADX WARN: Code duplicated, block: B:354:0x072b  */
    /* JADX WARN: Code duplicated, block: B:356:0x072e  */
    /* JADX WARN: Code duplicated, block: B:357:0x0731  */
    /* JADX WARN: Code duplicated, block: B:358:0x0734  */
    /* JADX WARN: Code duplicated, block: B:359:0x0737  */
    /* JADX WARN: Code duplicated, block: B:361:0x074b  */
    /* JADX WARN: Code duplicated, block: B:363:0x0751  */
    /* JADX WARN: Code duplicated, block: B:367:0x0761  */
    /* JADX WARN: Code duplicated, block: B:380:0x077b  */
    /* JADX WARN: Code duplicated, block: B:382:0x077e  */
    /* JADX WARN: Code duplicated, block: B:395:0x06a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x069d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x062c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x062f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:? A[LOOP:9: B:301:0x0619->B:417:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x0475 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0473 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:? A[LOOP:11: B:201:0x0460->B:422:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x0303 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:? A[LOOP:14: B:120:0x0309->B:430:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0142  */
    /* JADX WARN: Code duplicated, block: B:95:0x0283  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        X7 x7;
        int i;
        C7778sw1 c7778sw1;
        C7778sw1 c7778sw2;
        C7778sw1 c7778sw3;
        String lowerCase;
        List list;
        Iterator it;
        boolean z;
        int i2;
        C7778sw1 c7778sw4;
        C7778sw1 c7778sw5;
        ArrayList arrayList;
        C7778sw1 c7778sw6;
        int iL;
        int i3;
        Iterator it2;
        Object next;
        C7243qw1 c7243qw1;
        Long lValueOf;
        List list2;
        Iterator it3;
        boolean z2;
        boolean z3;
        Object obj4;
        X7 x8;
        Object c7510rw1;
        List list3;
        Iterator it4;
        Integer numValueOf;
        int i4;
        Long lValueOf2;
        C7778sw1 c7778sw7;
        X7 x9;
        long jLongValue;
        long j;
        char cCharAt;
        char cCharAt2;
        X7 x10;
        int[] iArr;
        int i5;
        Integer numValueOf2;
        int i6;
        String str;
        boolean z4;
        boolean z5;
        int iA;
        Q7 q7;
        boolean z6;
        String str2;
        boolean z7;
        InterfaceC7593sE1 interfaceC7593sE1;
        Object nu1;
        int iIntValue = ((Number) obj).intValue();
        String str3 = (String) obj2;
        Sb3 sb3C = this.P.e != null ? Ub3.c(str3, iIntValue, ((Boolean) obj3).booleanValue()) : null;
        boolean z8 = false;
        if (sb3C != null) {
            if (sb3C.equals(WE1.c)) {
                C4696hQ1 c4696hQ1 = this.Q;
                if (c4696hQ1.O) {
                    q7 = new Q7(EnumC6297nP0.X, AbstractC1329Mu.g("plan: a freshly minted bearer was refused too (HTTP ", iIntValue, ")"), null, iIntValue, AbstractC5868ln2.p0(600, str3), new GE1("unauthenticated"), 4);
                    return q7;
                }
                c4696hQ1.O = true;
                InterfaceC7593sE1 interfaceC7593sE2 = this.P.e;
                if (interfaceC7593sE2 != null) {
                    ((C8933xE1) interfaceC7593sE2).g(this.R);
                }
                this.P.h.k("AGENTIC plan bearer refused (HTTP " + iIntValue + ") - minting a new one, once");
                return null;
            }
            if (!(sb3C instanceof YE1)) {
                if (!(sb3C instanceof XE1)) {
                    throw new C6288nN();
                }
                XE1 xe1 = (XE1) sb3C;
                Bb3 bb3 = xe1.d;
                if (bb3 != null && (interfaceC7593sE1 = this.P.e) != null) {
                    ((C8933xE1) interfaceC7593sE1).m(bb3);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.P.h;
                String str4 = xe1.e;
                EnumC6297nP0 enumC6297nP0 = xe1.c;
                String strI = X7.i(xe1.d);
                StringBuilder sbL = AbstractC1329Mu.l("AGENTIC plan refused word=", iIntValue, str4, " http=", " fault=");
                sbL.append(enumC6297nP0);
                sbL.append(strI);
                interfaceC0139Bi0.k(sbL.toString());
                q7 = new Q7(xe1.c, AbstractC0094Ax.i("plan: ", xe1.e, " (HTTP ", iIntValue, ")"), null, iIntValue, AbstractC5868ln2.p0(600, str3), xe1.d, 4);
            } else if (this.S) {
                try {
                    nu1 = new JSONObject(str3).optString("reason");
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = "";
                }
                String str5 = (String) nu1;
                EnumC6297nP0 enumC6297nP1 = EnumC6297nP0.f0;
                if (str5.length() == 0) {
                    str5 = "-";
                }
                q7 = new Q7(enumC6297nP1, "speculative call: plan busy reason=" + ((Object) str5) + " - not waited for", null, iIntValue, AbstractC5868ln2.p0(600, str3), new BE1(((YE1) sb3C).c), 4);
            } else {
                C5230jQ1 c5230jQ1 = this.T;
                int i7 = c5230jQ1.O;
                if (i7 < 2) {
                    c5230jQ1.O = i7 + 1;
                    YE1 ye1 = (YE1) sb3C;
                    this.P.h.k(AbstractC1329Mu.e(iIntValue, AbstractC9316yf3.i(ye1.c, 1, 8), "AGENTIC plan busy (HTTP ", ") - waiting ", "s as asked, then sending again"));
                    X7 x11 = this.P;
                    int i8 = ye1.c;
                    SD0 sd0 = this.U;
                    x11.getClass();
                    long jI = (((long) AbstractC9316yf3.i(i8, 1, 8)) * 1000) + System.currentTimeMillis();
                    while (System.currentTimeMillis() < jI) {
                        if (sd0 == null || sd0.c()) {
                            try {
                                Thread.sleep(200L);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        if (!z8) {
                            return new Q7(EnumC6297nP0.X, "cancelled while the plan was busy", null, 0, null, null, 60);
                        }
                        return null;
                    }
                    if (sd0 != null && !sd0.c()) {
                        z8 = true;
                    }
                    z8 = !z8;
                    if (!z8) {
                        return new Q7(EnumC6297nP0.X, "cancelled while the plan was busy", null, 0, null, null, 60);
                    }
                    return null;
                }
                q7 = new Q7(EnumC6297nP0.f0, AbstractC1329Mu.g("plan still busy after ", i7, " wait(s)"), null, iIntValue, AbstractC5868ln2.p0(600, str3), new BE1(((YE1) sb3C).c), 4);
            }
            return q7;
        }
        if (this.V && iIntValue == 400 && AbstractC5868ln2.x(str3, "temperature", true)) {
            this.P.o.c = true;
        } else if (this.W && iIntValue == 400 && AbstractC5868ln2.x(str3, "stream_options", true)) {
            this.P.o.g = true;
            X7 x12 = this.P;
            x12.h.k("AGENTIC llm stream_options refused (HTTP " + iIntValue + ") - sending again without it, kept for " + x12.b);
        } else if (!this.P.o.h && (iIntValue == 400 || iIntValue == 422)) {
            List list4 = X7.q;
            String lowerCase2 = str3.toLowerCase(Locale.ROOT);
            List list5 = X7.q;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator it5 = list5.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z7 = false;
                        break;
                    }
                    if (AbstractC5868ln2.x(lowerCase2, (String) it5.next(), false)) {
                        z7 = true;
                        break;
                    }
                }
            } else {
                z7 = false;
                break;
            }
            if (z7) {
                this.P.o.h = true;
                X7 x13 = this.P;
                x13.h.k("AGENTIC llm user messages in a row refused (HTTP " + iIntValue + ") - sending again with them joined, kept for " + x13.b);
            } else if (this.X) {
                x7 = this.P;
                i = this.Y;
                x7.getClass();
                int[] iArr2 = AbstractC8046tw1.a;
                c7778sw1 = C7778sw1.a;
                c7778sw2 = C7778sw1.c;
                c7778sw3 = C7778sw1.b;
                if (iIntValue != 400) {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    list = AbstractC8046tw1.c;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (iIntValue == 429) {
                        if (z) {
                            c7510rw1 = c7778sw3;
                        } else {
                            c7510rw1 = c7778sw1;
                        }
                        obj4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        x8 = x7;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        i2 = 0;
                        while (i2 < lowerCase.length()) {
                            cCharAt = lowerCase.charAt(i2);
                            if ('0' <= cCharAt) {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            } else {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            }
                        }
                        str3 = str3;
                        c7778sw4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        arrayList = new ArrayList();
                        for (Object obj5 : arrayList2) {
                            C7778sw1 c7778sw8 = c7778sw3;
                            if (((C7243qw1) obj5).a != iIntValue) {
                                arrayList.add(obj5);
                            }
                            c7778sw3 = c7778sw8;
                        }
                        c7778sw6 = c7778sw3;
                        iL = AbstractC5868ln2.L(lowerCase, "afford", 0, false, 6);
                        String str6 = " \t\"'`:*([";
                        if (iL < 0) {
                            lValueOf = null;
                        } else {
                            i3 = iL + 6;
                            while (i3 < lowerCase.length()) {
                                i3++;
                            }
                            it2 = arrayList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((C7243qw1) next).b != i3);
                            c7243qw1 = (C7243qw1) next;
                            if (c7243qw1 != null) {
                                lValueOf = Long.valueOf(c7243qw1.a);
                            } else {
                                lValueOf = null;
                            }
                        }
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                            if (jLongValue < 2048) {
                                c7510rw1 = c7778sw4;
                                obj4 = c7510rw1;
                            } else {
                                j = jLongValue / ((long) 2);
                                if (j >= 2048) {
                                    jLongValue = j;
                                }
                                if (jLongValue < i) {
                                    c7510rw1 = new C7510rw1((int) jLongValue);
                                } else {
                                    c7510rw1 = c7778sw4;
                                }
                                obj4 = c7778sw4;
                            }
                            c7778sw3 = c7778sw6;
                            x8 = x7;
                        } else {
                            list2 = AbstractC8046tw1.b;
                            if (list2 instanceof Collection) {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (z3) {
                                if (AbstractC5868ln2.x(lowerCase, "context length", z2)) {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                } else {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                }
                                if (numValueOf != null) {
                                    c7510rw1 = new C7510rw1(numValueOf.intValue());
                                }
                            } else {
                                obj4 = c7778sw4;
                                z = z;
                                c7778sw3 = c7778sw6;
                                x8 = x7;
                                z3 = z3;
                            }
                            if (iIntValue != 402) {
                                if (!AbstractC5868ln2.x(lowerCase, "unsupported_parameter", false)) {
                                    if (AbstractC5868ln2.x(lowerCase, "max_tokens", false)) {
                                        list3 = AbstractC8046tw1.e;
                                        if (list3 instanceof Collection) {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (z3) {
                                        c7510rw1 = c7778sw3;
                                    } else {
                                        c7510rw1 = c7778sw3;
                                    }
                                }
                                c7510rw1 = c7778sw5;
                            } else if (z3) {
                                c7510rw1 = c7778sw3;
                            } else {
                                c7510rw1 = c7778sw3;
                            }
                        }
                    }
                } else {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    list = AbstractC8046tw1.c;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (iIntValue == 429) {
                        if (z) {
                            c7510rw1 = c7778sw3;
                        } else {
                            c7510rw1 = c7778sw1;
                        }
                        obj4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        x8 = x7;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        i2 = 0;
                        while (i2 < lowerCase.length()) {
                            cCharAt = lowerCase.charAt(i2);
                            if ('0' <= cCharAt) {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            } else {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            }
                        }
                        str3 = str3;
                        c7778sw4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            C7778sw1 c7778sw9 = c7778sw3;
                            if (((C7243qw1) obj5).a != iIntValue) {
                                arrayList.add(obj5);
                            }
                            c7778sw3 = c7778sw9;
                        }
                        c7778sw6 = c7778sw3;
                        iL = AbstractC5868ln2.L(lowerCase, "afford", 0, false, 6);
                        String str7 = " \t\"'`:*([";
                        if (iL < 0) {
                            lValueOf = null;
                        } else {
                            i3 = iL + 6;
                            while (i3 < lowerCase.length()) {
                                i3++;
                            }
                            it2 = arrayList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((C7243qw1) next).b != i3);
                            c7243qw1 = (C7243qw1) next;
                            if (c7243qw1 != null) {
                                lValueOf = Long.valueOf(c7243qw1.a);
                            } else {
                                lValueOf = null;
                            }
                        }
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                            if (jLongValue < 2048) {
                                c7510rw1 = c7778sw4;
                                obj4 = c7510rw1;
                            } else {
                                j = jLongValue / ((long) 2);
                                if (j >= 2048) {
                                    jLongValue = j;
                                }
                                if (jLongValue < i) {
                                    c7510rw1 = new C7510rw1((int) jLongValue);
                                } else {
                                    c7510rw1 = c7778sw4;
                                }
                                obj4 = c7778sw4;
                            }
                            c7778sw3 = c7778sw6;
                            x8 = x7;
                        } else {
                            list2 = AbstractC8046tw1.b;
                            if (list2 instanceof Collection) {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (z3) {
                                if (AbstractC5868ln2.x(lowerCase, "context length", z2)) {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                } else {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                }
                                if (numValueOf != null) {
                                    c7510rw1 = new C7510rw1(numValueOf.intValue());
                                }
                            } else {
                                obj4 = c7778sw4;
                                z = z;
                                c7778sw3 = c7778sw6;
                                x8 = x7;
                                z3 = z3;
                            }
                            if (iIntValue != 402) {
                                if (!AbstractC5868ln2.x(lowerCase, "unsupported_parameter", false)) {
                                    if (AbstractC5868ln2.x(lowerCase, "max_tokens", false)) {
                                        list3 = AbstractC8046tw1.e;
                                        if (list3 instanceof Collection) {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (z3) {
                                        c7510rw1 = c7778sw3;
                                    } else {
                                        c7510rw1 = c7778sw3;
                                    }
                                }
                                c7510rw1 = c7778sw5;
                            } else if (z3) {
                                c7510rw1 = c7778sw3;
                            } else {
                                c7510rw1 = c7778sw3;
                            }
                        }
                    }
                }
                if (c7510rw1 instanceof C7510rw1) {
                    X7 x14 = x8;
                    C7510rw1 c7510rw2 = (C7510rw1) c7510rw1;
                    x14.o.e = c7510rw2.a;
                    InterfaceC0139Bi0 interfaceC0139Bi1 = x14.h;
                    int i9 = c7510rw2.a;
                    String str8 = x14.b;
                    StringBuilder sbK = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") - the server allows ");
                    sbK.append(i9);
                    sbK.append("; sent again, kept for ");
                    sbK.append(str8);
                    interfaceC0139Bi1.k(sbK.toString());
                } else {
                    x10 = x8;
                    if (c7510rw1.equals(c7778sw5)) {
                        if (c7510rw1.equals(c7778sw3)) {
                            iArr = AbstractC8046tw1.a;
                            i5 = 0;
                            while (true) {
                                if (i5 < 3) {
                                    numValueOf2 = null;
                                    break;
                                }
                                i6 = iArr[i5];
                                if (i6 < i) {
                                    numValueOf2 = Integer.valueOf(i6);
                                    break;
                                }
                                i5++;
                            }
                            if (numValueOf2 != null) {
                                x10.o.e = numValueOf2.intValue();
                                InterfaceC0139Bi0 interfaceC0139Bi2 = x10.h;
                                String str9 = x10.b;
                                StringBuilder sbK2 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") with no limit named - stepping down to ");
                                sbK2.append(numValueOf2);
                                sbK2.append(" for ");
                                sbK2.append(str9);
                                interfaceC0139Bi2.k(sbK2.toString());
                            }
                        } else {
                            c7510rw1.equals(obj4);
                        }
                        if (iIntValue == 400) {
                            str = str3;
                            z4 = false;
                            z5 = z4;
                        } else {
                            str = str3;
                            z4 = false;
                            z5 = z4;
                        }
                    } else if (AbstractC2894ag3.b(x10.o.b, "max_tokens")) {
                        x10.o.b = "max_completion_tokens";
                    } else if (iIntValue == 400) {
                        str = str3;
                        z4 = false;
                        z5 = z4;
                    } else {
                        str = str3;
                        z4 = false;
                        z5 = z4;
                    }
                    if (z5) {
                        return null;
                    }
                    List list6 = XW1.a;
                    iA = XW1.a(iIntValue, str, this.Z);
                    if (iA != 0) {
                        if (!this.a0.O) {
                            int[] iArr3 = AbstractC8046tw1.a;
                            if (this.Y > 2048) {
                                z6 = z4;
                            } else {
                                z6 = z4;
                            }
                            if (z6) {
                                this.P.o.f = true;
                                this.a0.O = true;
                                this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                            }
                        }
                        LQ1 lq1 = EnumC6297nP0.O;
                        EnumC6297nP0 enumC6297nP0A = AbstractC2734a52.a(iIntValue, str);
                        this.P.getClass();
                        q7 = new Q7(enumC6297nP0A, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                        return q7;
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi3 = this.P.h;
                    StringBuilder sbH = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                    if (iA != 1) {
                        str2 = "FULL";
                    } else if (iA != 2) {
                        str2 = "SORT_ONLY";
                    } else if (iA != 3) {
                        str2 = "null";
                    } else {
                        str2 = "OFF";
                    }
                    sbH.append(str2);
                    interfaceC0139Bi3.k(sbH.toString());
                    this.P.o.d = iA;
                }
                str = str3;
                z5 = true;
                z4 = false;
                if (z5) {
                    return null;
                }
                List list7 = XW1.a;
                iA = XW1.a(iIntValue, str, this.Z);
                if (iA != 0) {
                    if (!this.a0.O) {
                        int[] iArr4 = AbstractC8046tw1.a;
                        if (this.Y > 2048) {
                            z6 = z4;
                        } else {
                            z6 = z4;
                        }
                        if (z6) {
                            this.P.o.f = true;
                            this.a0.O = true;
                            this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                        }
                    }
                    LQ1 lq2 = EnumC6297nP0.O;
                    EnumC6297nP0 enumC6297nP0A2 = AbstractC2734a52.a(iIntValue, str);
                    this.P.getClass();
                    q7 = new Q7(enumC6297nP0A2, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                    return q7;
                }
                InterfaceC0139Bi0 interfaceC0139Bi4 = this.P.h;
                StringBuilder sbH2 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                if (iA != 1) {
                    str2 = "FULL";
                } else if (iA != 2) {
                    str2 = "SORT_ONLY";
                } else if (iA != 3) {
                    str2 = "null";
                } else {
                    str2 = "OFF";
                }
                sbH2.append(str2);
                interfaceC0139Bi4.k(sbH2.toString());
                this.P.o.d = iA;
            } else {
                x7 = this.P;
                i = this.Y;
                x7.getClass();
                int[] iArr5 = AbstractC8046tw1.a;
                c7778sw1 = C7778sw1.a;
                c7778sw2 = C7778sw1.c;
                c7778sw3 = C7778sw1.b;
                if (iIntValue != 400) {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    list = AbstractC8046tw1.c;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (iIntValue == 429) {
                        if (z) {
                            c7510rw1 = c7778sw3;
                        } else {
                            c7510rw1 = c7778sw1;
                        }
                        obj4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        x8 = x7;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        i2 = 0;
                        while (i2 < lowerCase.length()) {
                            cCharAt = lowerCase.charAt(i2);
                            if ('0' <= cCharAt) {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            } else {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            }
                        }
                        str3 = str3;
                        c7778sw4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            C7778sw1 c7778sw10 = c7778sw3;
                            if (((C7243qw1) obj5).a != iIntValue) {
                                arrayList.add(obj5);
                            }
                            c7778sw3 = c7778sw10;
                        }
                        c7778sw6 = c7778sw3;
                        iL = AbstractC5868ln2.L(lowerCase, "afford", 0, false, 6);
                        String str10 = " \t\"'`:*([";
                        if (iL < 0) {
                            lValueOf = null;
                        } else {
                            i3 = iL + 6;
                            while (i3 < lowerCase.length()) {
                                i3++;
                            }
                            it2 = arrayList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((C7243qw1) next).b != i3);
                            c7243qw1 = (C7243qw1) next;
                            if (c7243qw1 != null) {
                                lValueOf = Long.valueOf(c7243qw1.a);
                            } else {
                                lValueOf = null;
                            }
                        }
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                            if (jLongValue < 2048) {
                                c7510rw1 = c7778sw4;
                                obj4 = c7510rw1;
                            } else {
                                j = jLongValue / ((long) 2);
                                if (j >= 2048) {
                                    jLongValue = j;
                                }
                                if (jLongValue < i) {
                                    c7510rw1 = new C7510rw1((int) jLongValue);
                                } else {
                                    c7510rw1 = c7778sw4;
                                }
                                obj4 = c7778sw4;
                            }
                            c7778sw3 = c7778sw6;
                            x8 = x7;
                        } else {
                            list2 = AbstractC8046tw1.b;
                            if (list2 instanceof Collection) {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (z3) {
                                if (AbstractC5868ln2.x(lowerCase, "context length", z2)) {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                } else {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                }
                                if (numValueOf != null) {
                                    c7510rw1 = new C7510rw1(numValueOf.intValue());
                                }
                            } else {
                                obj4 = c7778sw4;
                                z = z;
                                c7778sw3 = c7778sw6;
                                x8 = x7;
                                z3 = z3;
                            }
                            if (iIntValue != 402) {
                                if (!AbstractC5868ln2.x(lowerCase, "unsupported_parameter", false)) {
                                    if (AbstractC5868ln2.x(lowerCase, "max_tokens", false)) {
                                        list3 = AbstractC8046tw1.e;
                                        if (list3 instanceof Collection) {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (z3) {
                                        c7510rw1 = c7778sw3;
                                    } else {
                                        c7510rw1 = c7778sw3;
                                    }
                                }
                                c7510rw1 = c7778sw5;
                            } else if (z3) {
                                c7510rw1 = c7778sw3;
                            } else {
                                c7510rw1 = c7778sw3;
                            }
                        }
                    }
                } else {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    list = AbstractC8046tw1.c;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (iIntValue == 429) {
                        if (z) {
                            c7510rw1 = c7778sw3;
                        } else {
                            c7510rw1 = c7778sw1;
                        }
                        obj4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        x8 = x7;
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        i2 = 0;
                        while (i2 < lowerCase.length()) {
                            cCharAt = lowerCase.charAt(i2);
                            if ('0' <= cCharAt) {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            } else {
                                i2++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            }
                        }
                        str3 = str3;
                        c7778sw4 = c7778sw1;
                        c7778sw5 = c7778sw2;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            C7778sw1 c7778sw11 = c7778sw3;
                            if (((C7243qw1) obj5).a != iIntValue) {
                                arrayList.add(obj5);
                            }
                            c7778sw3 = c7778sw11;
                        }
                        c7778sw6 = c7778sw3;
                        iL = AbstractC5868ln2.L(lowerCase, "afford", 0, false, 6);
                        String str11 = " \t\"'`:*([";
                        if (iL < 0) {
                            lValueOf = null;
                        } else {
                            i3 = iL + 6;
                            while (i3 < lowerCase.length()) {
                                i3++;
                            }
                            it2 = arrayList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((C7243qw1) next).b != i3);
                            c7243qw1 = (C7243qw1) next;
                            if (c7243qw1 != null) {
                                lValueOf = Long.valueOf(c7243qw1.a);
                            } else {
                                lValueOf = null;
                            }
                        }
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                            if (jLongValue < 2048) {
                                c7510rw1 = c7778sw4;
                                obj4 = c7510rw1;
                            } else {
                                j = jLongValue / ((long) 2);
                                if (j >= 2048) {
                                    jLongValue = j;
                                }
                                if (jLongValue < i) {
                                    c7510rw1 = new C7510rw1((int) jLongValue);
                                } else {
                                    c7510rw1 = c7778sw4;
                                }
                                obj4 = c7778sw4;
                            }
                            c7778sw3 = c7778sw6;
                            x8 = x7;
                        } else {
                            list2 = AbstractC8046tw1.b;
                            if (list2 instanceof Collection) {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        z3 = false;
                                        break;
                                    }
                                    z2 = false;
                                    if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (z3) {
                                if (AbstractC5868ln2.x(lowerCase, "context length", z2)) {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                } else {
                                    obj4 = c7778sw4;
                                    z = z;
                                    c7778sw3 = c7778sw6;
                                    x8 = x7;
                                    z3 = z3;
                                }
                                if (numValueOf != null) {
                                    c7510rw1 = new C7510rw1(numValueOf.intValue());
                                }
                            } else {
                                obj4 = c7778sw4;
                                z = z;
                                c7778sw3 = c7778sw6;
                                x8 = x7;
                                z3 = z3;
                            }
                            if (iIntValue != 402) {
                                if (!AbstractC5868ln2.x(lowerCase, "unsupported_parameter", false)) {
                                    if (AbstractC5868ln2.x(lowerCase, "max_tokens", false)) {
                                        list3 = AbstractC8046tw1.e;
                                        if (list3 instanceof Collection) {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it4 = list3.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (z3) {
                                        c7510rw1 = c7778sw3;
                                    } else {
                                        c7510rw1 = c7778sw3;
                                    }
                                }
                                c7510rw1 = c7778sw5;
                            } else if (z3) {
                                c7510rw1 = c7778sw3;
                            } else {
                                c7510rw1 = c7778sw3;
                            }
                        }
                    }
                }
                if (c7510rw1 instanceof C7510rw1) {
                    X7 x15 = x8;
                    C7510rw1 c7510rw3 = (C7510rw1) c7510rw1;
                    x15.o.e = c7510rw3.a;
                    InterfaceC0139Bi0 interfaceC0139Bi5 = x15.h;
                    int i10 = c7510rw3.a;
                    String str12 = x15.b;
                    StringBuilder sbK3 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") - the server allows ");
                    sbK3.append(i10);
                    sbK3.append("; sent again, kept for ");
                    sbK3.append(str12);
                    interfaceC0139Bi5.k(sbK3.toString());
                } else {
                    x10 = x8;
                    if (c7510rw1.equals(c7778sw5)) {
                        if (c7510rw1.equals(c7778sw3)) {
                            iArr = AbstractC8046tw1.a;
                            i5 = 0;
                            while (true) {
                                if (i5 < 3) {
                                    numValueOf2 = null;
                                    break;
                                }
                                i6 = iArr[i5];
                                if (i6 < i) {
                                    numValueOf2 = Integer.valueOf(i6);
                                    break;
                                }
                                i5++;
                            }
                            if (numValueOf2 != null) {
                                x10.o.e = numValueOf2.intValue();
                                InterfaceC0139Bi0 interfaceC0139Bi6 = x10.h;
                                String str13 = x10.b;
                                StringBuilder sbK4 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") with no limit named - stepping down to ");
                                sbK4.append(numValueOf2);
                                sbK4.append(" for ");
                                sbK4.append(str13);
                                interfaceC0139Bi6.k(sbK4.toString());
                            }
                        } else {
                            c7510rw1.equals(obj4);
                        }
                        if (iIntValue == 400) {
                            str = str3;
                            z4 = false;
                            z5 = z4;
                        } else {
                            str = str3;
                            z4 = false;
                            z5 = z4;
                        }
                    } else if (AbstractC2894ag3.b(x10.o.b, "max_tokens")) {
                        x10.o.b = "max_completion_tokens";
                    } else if (iIntValue == 400) {
                        str = str3;
                        z4 = false;
                        z5 = z4;
                    } else {
                        str = str3;
                        z4 = false;
                        z5 = z4;
                    }
                    if (z5) {
                        return null;
                    }
                    List list8 = XW1.a;
                    iA = XW1.a(iIntValue, str, this.Z);
                    if (iA != 0) {
                        if (!this.a0.O) {
                            int[] iArr6 = AbstractC8046tw1.a;
                            if (this.Y > 2048) {
                                z6 = z4;
                            } else {
                                z6 = z4;
                            }
                            if (z6) {
                                this.P.o.f = true;
                                this.a0.O = true;
                                this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                            }
                        }
                        LQ1 lq3 = EnumC6297nP0.O;
                        EnumC6297nP0 enumC6297nP0A3 = AbstractC2734a52.a(iIntValue, str);
                        this.P.getClass();
                        q7 = new Q7(enumC6297nP0A3, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                        return q7;
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi7 = this.P.h;
                    StringBuilder sbH3 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                    if (iA != 1) {
                        str2 = "FULL";
                    } else if (iA != 2) {
                        str2 = "SORT_ONLY";
                    } else if (iA != 3) {
                        str2 = "null";
                    } else {
                        str2 = "OFF";
                    }
                    sbH3.append(str2);
                    interfaceC0139Bi7.k(sbH3.toString());
                    this.P.o.d = iA;
                }
                str = str3;
                z5 = true;
                z4 = false;
                if (z5) {
                    return null;
                }
                List list9 = XW1.a;
                iA = XW1.a(iIntValue, str, this.Z);
                if (iA != 0) {
                    if (!this.a0.O) {
                        int[] iArr7 = AbstractC8046tw1.a;
                        if (this.Y > 2048) {
                            z6 = z4;
                        } else {
                            z6 = z4;
                        }
                        if (z6) {
                            this.P.o.f = true;
                            this.a0.O = true;
                            this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                        }
                    }
                    LQ1 lq4 = EnumC6297nP0.O;
                    EnumC6297nP0 enumC6297nP0A4 = AbstractC2734a52.a(iIntValue, str);
                    this.P.getClass();
                    q7 = new Q7(enumC6297nP0A4, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                    return q7;
                }
                InterfaceC0139Bi0 interfaceC0139Bi8 = this.P.h;
                StringBuilder sbH4 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                if (iA != 1) {
                    str2 = "FULL";
                } else if (iA != 2) {
                    str2 = "SORT_ONLY";
                } else if (iA != 3) {
                    str2 = "null";
                } else {
                    str2 = "OFF";
                }
                sbH4.append(str2);
                interfaceC0139Bi8.k(sbH4.toString());
                this.P.o.d = iA;
            }
        } else if (this.X || !((iIntValue == 400 || iIntValue == 422) && (AbstractC5868ln2.x(str3, "reasoning", true) || AbstractC5868ln2.x(str3, "thinking", true)))) {
            x7 = this.P;
            i = this.Y;
            x7.getClass();
            int[] iArr8 = AbstractC8046tw1.a;
            c7778sw1 = C7778sw1.a;
            c7778sw2 = C7778sw1.c;
            c7778sw3 = C7778sw1.b;
            if (iIntValue != 400 || iIntValue == 402 || iIntValue == 413 || iIntValue == 422 || iIntValue == 429) {
                lowerCase = str3.toLowerCase(Locale.ROOT);
                list = AbstractC8046tw1.c;
                if (!(list instanceof Collection) && list.isEmpty()) {
                    z = false;
                    break;
                }
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                        z = true;
                        break;
                    }
                }
                if (iIntValue == 429) {
                    if (z) {
                        c7510rw1 = c7778sw3;
                    } else {
                        c7510rw1 = c7778sw1;
                    }
                    obj4 = c7778sw1;
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    i2 = 0;
                    while (i2 < lowerCase.length()) {
                        cCharAt = lowerCase.charAt(i2);
                        if ('0' <= cCharAt || cCharAt >= ':') {
                            i2++;
                            c7778sw1 = c7778sw1;
                            str3 = str3;
                            c7778sw2 = c7778sw2;
                        } else {
                            int i11 = i2;
                            long jCharAt = 0;
                            while (i11 < lowerCase.length() && '0' <= (cCharAt2 = lowerCase.charAt(i11)) && cCharAt2 < ':') {
                                if (i11 - i2 < 9) {
                                    jCharAt = (jCharAt * ((long) 10)) + ((long) (lowerCase.charAt(i11) - '0'));
                                }
                                i11++;
                                c7778sw1 = c7778sw1;
                                str3 = str3;
                                c7778sw2 = c7778sw2;
                            }
                            String str14 = str3;
                            C7778sw1 c7778sw12 = c7778sw1;
                            C7778sw1 c7778sw13 = c7778sw2;
                            long j2 = jCharAt;
                            if (i11 - i2 <= 9) {
                                arrayList6.add(new C7243qw1(j2, i2, i11));
                            }
                            c7778sw1 = c7778sw12;
                            i2 = i11;
                            str3 = str14;
                            c7778sw2 = c7778sw13;
                        }
                    }
                    str3 = str3;
                    c7778sw4 = c7778sw1;
                    c7778sw5 = c7778sw2;
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        C7778sw1 c7778sw14 = c7778sw3;
                        if (((C7243qw1) obj5).a != iIntValue) {
                            arrayList.add(obj5);
                        }
                        c7778sw3 = c7778sw14;
                    }
                    c7778sw6 = c7778sw3;
                    iL = AbstractC5868ln2.L(lowerCase, "afford", 0, false, 6);
                    String str15 = " \t\"'`:*([";
                    if (iL < 0) {
                        lValueOf = null;
                    } else {
                        i3 = iL + 6;
                        while (i3 < lowerCase.length() && AbstractC5868ln2.y(" \t\"'`:*([", lowerCase.charAt(i3))) {
                            i3++;
                        }
                        it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (((C7243qw1) next).b != i3);
                        c7243qw1 = (C7243qw1) next;
                        if (c7243qw1 != null) {
                            lValueOf = Long.valueOf(c7243qw1.a);
                        } else {
                            lValueOf = null;
                        }
                    }
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                        if (jLongValue < 2048) {
                            c7510rw1 = c7778sw4;
                            obj4 = c7510rw1;
                        } else {
                            j = jLongValue / ((long) 2);
                            if (j >= 2048) {
                                jLongValue = j;
                            }
                            if (jLongValue < i) {
                                c7510rw1 = new C7510rw1((int) jLongValue);
                            } else {
                                c7510rw1 = c7778sw4;
                            }
                            obj4 = c7778sw4;
                        }
                        c7778sw3 = c7778sw6;
                        x8 = x7;
                    } else {
                        list2 = AbstractC8046tw1.b;
                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                            it3 = list2.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z2 = false;
                                    z3 = false;
                                    break;
                                }
                                z2 = false;
                                if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                    z3 = true;
                                    break;
                                }
                            }
                        } else {
                            z3 = false;
                            z2 = false;
                        }
                        if (z3) {
                            if (AbstractC5868ln2.x(lowerCase, "context length", z2) || AbstractC5868ln2.x(lowerCase, "context window", z2)) {
                                obj4 = c7778sw4;
                                z = z;
                                c7778sw3 = c7778sw6;
                                x8 = x7;
                                z3 = z3;
                            } else {
                                Iterator it6 = arrayList.iterator();
                                long j3 = -1;
                                while (it6.hasNext()) {
                                    Iterator it7 = it6;
                                    C7243qw1 c7243qw2 = (C7243qw1) it6.next();
                                    C7778sw1 c7778sw15 = c7778sw6;
                                    int i12 = c7243qw2.b;
                                    while (true) {
                                        c7778sw7 = c7778sw4;
                                        if (i12 <= 0 || !AbstractC5868ln2.y(str15, lowerCase.charAt(i12 - 1))) {
                                            break;
                                        }
                                        i12--;
                                        c7778sw4 = c7778sw7;
                                    }
                                    String str16 = str15;
                                    String strSubstring = lowerCase.substring(Math.max(0, i12 - 32), i12);
                                    List list10 = AbstractC8046tw1.d;
                                    if (!(list10 instanceof Collection) || !list10.isEmpty()) {
                                        Iterator it8 = list10.iterator();
                                        while (true) {
                                            if (it8.hasNext()) {
                                                Iterator it9 = it8;
                                                if (AbstractC8011tn2.l(strSubstring, (String) it8.next(), false)) {
                                                    int i13 = c7243qw2.c;
                                                    boolean zX = AbstractC5868ln2.x(lowerCase.substring(i13, Math.min(lowerCase.length(), i13 + 14)), "exclusive", false);
                                                    long j4 = c7243qw2.a;
                                                    if (zX) {
                                                        j4--;
                                                    }
                                                    if (j4 >= 256) {
                                                        x9 = x7;
                                                        if (j4 < i && j4 > j3) {
                                                            j3 = j4;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    it8 = it9;
                                                }
                                            }
                                            x9 = x7;
                                            break;
                                        }
                                    }
                                    x9 = x7;
                                    break;
                                    break;
                                    x7 = x9;
                                    c7778sw6 = c7778sw15;
                                    it6 = it7;
                                    c7778sw4 = c7778sw7;
                                    str15 = str16;
                                }
                                obj4 = c7778sw4;
                                c7778sw3 = c7778sw6;
                                x8 = x7;
                                int iL2 = AbstractC5868ln2.L(lowerCase, "range", 0, false, 6);
                                if (iL2 < 0) {
                                    iL2 = AbstractC5868ln2.L(lowerCase, "between", 0, false, 6);
                                }
                                if (iL2 < 0) {
                                    lValueOf2 = null;
                                } else {
                                    Iterator it10 = arrayList.iterator();
                                    int i14 = 0;
                                    while (true) {
                                        if (!it10.hasNext()) {
                                            i14 = -1;
                                            break;
                                        }
                                        if (((C7243qw1) it10.next()).b >= iL2) {
                                            break;
                                        }
                                        i14++;
                                    }
                                    if (i14 < 0 || (i4 = i14 + 1) >= arrayList.size()) {
                                        lValueOf2 = null;
                                    } else {
                                        C7243qw1 c7243qw3 = (C7243qw1) arrayList.get(i14);
                                        C7243qw1 c7243qw4 = (C7243qw1) arrayList.get(i4);
                                        if (c7243qw3.b - iL2 > 48 || c7243qw4.b - c7243qw3.c > 48) {
                                            lValueOf2 = null;
                                        } else {
                                            if (c7243qw4.a >= c7243qw3.a) {
                                                c7243qw3 = c7243qw4;
                                            }
                                            int i15 = c7243qw3.c;
                                            boolean zX2 = AbstractC5868ln2.x(lowerCase.substring(i15, Math.min(lowerCase.length(), i15 + 14)), "exclusive", false);
                                            long j5 = c7243qw3.a;
                                            if (zX2) {
                                                j5--;
                                            }
                                            lValueOf2 = Long.valueOf(j5);
                                        }
                                    }
                                }
                                if (lValueOf2 != null) {
                                    long jLongValue2 = lValueOf2.longValue();
                                    if (jLongValue2 >= 256 && jLongValue2 < i && jLongValue2 > j3) {
                                        j3 = jLongValue2;
                                    }
                                }
                                numValueOf = j3 > 0 ? Integer.valueOf((int) j3) : null;
                                if (numValueOf != null) {
                                    c7510rw1 = new C7510rw1(numValueOf.intValue());
                                }
                            }
                            if (numValueOf != null) {
                                c7510rw1 = new C7510rw1(numValueOf.intValue());
                            }
                        } else {
                            obj4 = c7778sw4;
                            z = z;
                            c7778sw3 = c7778sw6;
                            x8 = x7;
                            z3 = z3;
                        }
                        if (iIntValue != 402) {
                            if (!AbstractC5868ln2.x(lowerCase, "unsupported_parameter", false)) {
                                if (AbstractC5868ln2.x(lowerCase, "max_tokens", false)) {
                                    list3 = AbstractC8046tw1.e;
                                    if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                        it4 = list3.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z3) {
                                    c7510rw1 = c7778sw3;
                                } else {
                                    c7510rw1 = c7778sw3;
                                }
                            }
                            c7510rw1 = c7778sw5;
                        } else if (z3 || z) {
                            c7510rw1 = c7778sw3;
                        } else {
                            c7510rw1 = obj4;
                        }
                    }
                }
                if (c7510rw1 instanceof C7510rw1) {
                    X7 x16 = x8;
                    C7510rw1 c7510rw4 = (C7510rw1) c7510rw1;
                    x16.o.e = c7510rw4.a;
                    InterfaceC0139Bi0 interfaceC0139Bi9 = x16.h;
                    int i16 = c7510rw4.a;
                    String str17 = x16.b;
                    StringBuilder sbK5 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") - the server allows ");
                    sbK5.append(i16);
                    sbK5.append("; sent again, kept for ");
                    sbK5.append(str17);
                    interfaceC0139Bi9.k(sbK5.toString());
                } else {
                    x10 = x8;
                    if (c7510rw1.equals(c7778sw5)) {
                        if (c7510rw1.equals(c7778sw3)) {
                            iArr = AbstractC8046tw1.a;
                            i5 = 0;
                            while (true) {
                                if (i5 < 3) {
                                    numValueOf2 = null;
                                    break;
                                }
                                i6 = iArr[i5];
                                if (i6 < i) {
                                    numValueOf2 = Integer.valueOf(i6);
                                    break;
                                }
                                i5++;
                            }
                            if (numValueOf2 != null) {
                                x10.o.e = numValueOf2.intValue();
                                InterfaceC0139Bi0 interfaceC0139Bi10 = x10.h;
                                String str18 = x10.b;
                                StringBuilder sbK6 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") with no limit named - stepping down to ");
                                sbK6.append(numValueOf2);
                                sbK6.append(" for ");
                                sbK6.append(str18);
                                interfaceC0139Bi10.k(sbK6.toString());
                            }
                        } else {
                            c7510rw1.equals(obj4);
                        }
                        if (iIntValue == 400) {
                            str = str3;
                            z4 = false;
                            z5 = z4;
                        } else {
                            str = str3;
                            z4 = false;
                            z5 = z4;
                        }
                    } else if (AbstractC2894ag3.b(x10.o.b, "max_tokens")) {
                        x10.o.b = "max_completion_tokens";
                    } else {
                        if (iIntValue == 400 || !AbstractC2894ag3.b(x10.o.b, "max_tokens")) {
                            str = str3;
                            z4 = false;
                        } else {
                            int[] iArr9 = AbstractC8046tw1.a;
                            str = str3;
                            String lowerCase3 = str.toLowerCase(Locale.ROOT);
                            z4 = false;
                            if (AbstractC5868ln2.x(lowerCase3, "max_tokens", false) || AbstractC5868ln2.x(lowerCase3, "max_completion_tokens", false) || AbstractC5868ln2.x(lowerCase3, "unsupported_parameter", false)) {
                                x10.o.b = "max_completion_tokens";
                                z5 = true;
                            }
                        }
                        z5 = z4;
                    }
                    if (z5) {
                        return null;
                    }
                    List list11 = XW1.a;
                    iA = XW1.a(iIntValue, str, this.Z);
                    if (iA != 0) {
                        if (!this.a0.O && !this.P.o.f) {
                            int[] iArr10 = AbstractC8046tw1.a;
                            if (this.Y > 2048 || 400 > iIntValue || iIntValue >= 500 || iIntValue == 401 || iIntValue == 402 || iIntValue == 403 || iIntValue == 408) {
                                z6 = z4;
                            } else {
                                z6 = true;
                            }
                            if (z6) {
                                this.P.o.f = true;
                                this.a0.O = true;
                                this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                            }
                        }
                        LQ1 lq5 = EnumC6297nP0.O;
                        EnumC6297nP0 enumC6297nP0A5 = AbstractC2734a52.a(iIntValue, str);
                        this.P.getClass();
                        q7 = new Q7(enumC6297nP0A5, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                        return q7;
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi11 = this.P.h;
                    StringBuilder sbH5 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                    if (iA != 1) {
                        str2 = "FULL";
                    } else if (iA != 2) {
                        str2 = "SORT_ONLY";
                    } else if (iA != 3) {
                        str2 = "null";
                    } else {
                        str2 = "OFF";
                    }
                    sbH5.append(str2);
                    interfaceC0139Bi11.k(sbH5.toString());
                    this.P.o.d = iA;
                }
                str = str3;
                z5 = true;
                z4 = false;
                if (z5) {
                    return null;
                }
                List list12 = XW1.a;
                iA = XW1.a(iIntValue, str, this.Z);
                if (iA != 0) {
                    if (!this.a0.O) {
                        int[] iArr11 = AbstractC8046tw1.a;
                        if (this.Y > 2048) {
                            z6 = z4;
                        } else {
                            z6 = z4;
                        }
                        if (z6) {
                            this.P.o.f = true;
                            this.a0.O = true;
                            this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                        }
                    }
                    LQ1 lq6 = EnumC6297nP0.O;
                    EnumC6297nP0 enumC6297nP0A6 = AbstractC2734a52.a(iIntValue, str);
                    this.P.getClass();
                    q7 = new Q7(enumC6297nP0A6, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                    return q7;
                }
                InterfaceC0139Bi0 interfaceC0139Bi12 = this.P.h;
                StringBuilder sbH6 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                if (iA != 1) {
                    str2 = "FULL";
                } else if (iA != 2) {
                    str2 = "SORT_ONLY";
                } else if (iA != 3) {
                    str2 = "null";
                } else {
                    str2 = "OFF";
                }
                sbH6.append(str2);
                interfaceC0139Bi12.k(sbH6.toString());
                this.P.o.d = iA;
            } else {
                c7510rw1 = c7778sw1;
                obj4 = c7510rw1;
            }
            c7778sw5 = c7778sw2;
            x8 = x7;
            if (c7510rw1 instanceof C7510rw1) {
                X7 x17 = x8;
                C7510rw1 c7510rw5 = (C7510rw1) c7510rw1;
                x17.o.e = c7510rw5.a;
                InterfaceC0139Bi0 interfaceC0139Bi13 = x17.h;
                int i17 = c7510rw5.a;
                String str19 = x17.b;
                StringBuilder sbK7 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") - the server allows ");
                sbK7.append(i17);
                sbK7.append("; sent again, kept for ");
                sbK7.append(str19);
                interfaceC0139Bi13.k(sbK7.toString());
            } else {
                x10 = x8;
                if (c7510rw1.equals(c7778sw5)) {
                    if (c7510rw1.equals(c7778sw3)) {
                        iArr = AbstractC8046tw1.a;
                        i5 = 0;
                        while (true) {
                            if (i5 < 3) {
                                numValueOf2 = null;
                                break;
                            }
                            i6 = iArr[i5];
                            if (i6 < i) {
                                numValueOf2 = Integer.valueOf(i6);
                                break;
                            }
                            i5++;
                        }
                        if (numValueOf2 != null) {
                            x10.o.e = numValueOf2.intValue();
                            InterfaceC0139Bi0 interfaceC0139Bi14 = x10.h;
                            String str110 = x10.b;
                            StringBuilder sbK8 = AbstractC1329Mu.k(i, iIntValue, "AGENTIC llm output cap ", " refused (HTTP ", ") with no limit named - stepping down to ");
                            sbK8.append(numValueOf2);
                            sbK8.append(" for ");
                            sbK8.append(str110);
                            interfaceC0139Bi14.k(sbK8.toString());
                        }
                    } else {
                        c7510rw1.equals(obj4);
                    }
                    if (iIntValue == 400) {
                        str = str3;
                        z4 = false;
                        z5 = z4;
                    } else {
                        str = str3;
                        z4 = false;
                        z5 = z4;
                    }
                } else if (AbstractC2894ag3.b(x10.o.b, "max_tokens")) {
                    x10.o.b = "max_completion_tokens";
                } else if (iIntValue == 400) {
                    str = str3;
                    z4 = false;
                    z5 = z4;
                } else {
                    str = str3;
                    z4 = false;
                    z5 = z4;
                }
                if (z5) {
                    return null;
                }
                List list13 = XW1.a;
                iA = XW1.a(iIntValue, str, this.Z);
                if (iA != 0) {
                    if (!this.a0.O) {
                        int[] iArr12 = AbstractC8046tw1.a;
                        if (this.Y > 2048) {
                            z6 = z4;
                        } else {
                            z6 = z4;
                        }
                        if (z6) {
                            this.P.o.f = true;
                            this.a0.O = true;
                            this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                        }
                    }
                    LQ1 lq7 = EnumC6297nP0.O;
                    EnumC6297nP0 enumC6297nP0A7 = AbstractC2734a52.a(iIntValue, str);
                    this.P.getClass();
                    q7 = new Q7(enumC6297nP0A7, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                    return q7;
                }
                InterfaceC0139Bi0 interfaceC0139Bi15 = this.P.h;
                StringBuilder sbH7 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
                if (iA != 1) {
                    str2 = "FULL";
                } else if (iA != 2) {
                    str2 = "SORT_ONLY";
                } else if (iA != 3) {
                    str2 = "null";
                } else {
                    str2 = "OFF";
                }
                sbH7.append(str2);
                interfaceC0139Bi15.k(sbH7.toString());
                this.P.o.d = iA;
            }
            str = str3;
            z5 = true;
            z4 = false;
            if (z5) {
                return null;
            }
            List list14 = XW1.a;
            iA = XW1.a(iIntValue, str, this.Z);
            if (iA != 0) {
                if (!this.a0.O) {
                    int[] iArr13 = AbstractC8046tw1.a;
                    if (this.Y > 2048) {
                        z6 = z4;
                    } else {
                        z6 = z4;
                    }
                    if (z6) {
                        this.P.o.f = true;
                        this.a0.O = true;
                        this.P.h.k(AbstractC1329Mu.e(this.Y, iIntValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                    }
                }
                LQ1 lq8 = EnumC6297nP0.O;
                EnumC6297nP0 enumC6297nP0A8 = AbstractC2734a52.a(iIntValue, str);
                this.P.getClass();
                q7 = new Q7(enumC6297nP0A8, AbstractC6079mb1.c(iIntValue, "HTTP ", ": ", AbstractC5868ln2.p0(160, X7.d(str))), null, iIntValue, AbstractC5868ln2.p0(600, str), null, 36);
                return q7;
            }
            InterfaceC0139Bi0 interfaceC0139Bi16 = this.P.h;
            StringBuilder sbH8 = AbstractC6079mb1.h("AGENTIC llm routing preference refused (HTTP ", iIntValue, ") - sending again at ");
            if (iA != 1) {
                str2 = "FULL";
            } else if (iA != 2) {
                str2 = "SORT_ONLY";
            } else if (iA != 3) {
                str2 = "null";
            } else {
                str2 = "OFF";
            }
            sbH8.append(str2);
            interfaceC0139Bi16.k(sbH8.toString());
            this.P.o.d = iA;
        } else {
            this.P.o.a = true;
            X7 x18 = this.P;
            x18.h.k("AGENTIC llm no-thinking field refused (HTTP " + iIntValue + ") - sending again without it, kept for " + x18.b);
        }
        return null;
    }
}
