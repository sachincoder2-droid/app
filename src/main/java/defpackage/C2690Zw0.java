package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Zw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2690Zw0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public ArrayList S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C2962ax0 W;
    public final /* synthetic */ C2378Ww0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2690Zw0(String str, C2962ax0 c2962ax0, C2378Ww0 c2378Ww0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
        this.W = c2962ax0;
        this.X = c2378Ww0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2690Zw0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2690Zw0 c2690Zw0 = new C2690Zw0(this.V, this.W, this.X, interfaceC4174fU);
        c2690Zw0.U = obj;
        return c2690Zw0;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0318  */
    /* JADX WARN: Code duplicated, block: B:155:0x0322  */
    /* JADX WARN: Code duplicated, block: B:158:0x032c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0333  */
    /* JADX WARN: Code duplicated, block: B:164:0x033d  */
    /* JADX WARN: Code duplicated, block: B:170:0x034d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0357  */
    /* JADX WARN: Code duplicated, block: B:176:0x0362 A[EDGE_INSN: B:200:0x0362->B:176:0x0362 BREAK  A[LOOP:4: B:162:0x0337->B:198:?]] */
    /* JADX WARN: Code duplicated, block: B:194:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[LOOP:3: B:153:0x031c->B:195:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[LOOP:4: B:162:0x0337->B:198:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0362 A[EDGE_INSN: B:200:0x0362->B:176:0x0362 BREAK  A[LOOP:4: B:162:0x0337->B:198:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[LOOP:5: B:171:0x0351->B:201:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objA;
        ArrayList arrayList;
        Object nu1;
        int i;
        Iterator it;
        Iterator it2;
        Iterator it3;
        EnumC5638kx0 enumC5638kx0;
        Object nu2;
        Object c3230bx0;
        String str;
        XU xu = XU.O;
        int i2 = this.T;
        String str2 = this.V;
        C2962ax0 c2962ax0 = this.W;
        if (i2 == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.U;
            if (AbstractC8011tn2.o(str2)) {
                return new C1962Sw0(6, "kya badalna hai wo khaali hai");
            }
            ArrayList arrayListL = c2962ax0.a.l();
            this.U = wu;
            this.S = arrayListL;
            this.T = 1;
            objA = C2962ax0.a(c2962ax0, this);
            if (objA == xu) {
                return xu;
            }
            arrayList = arrayListL;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = this.S;
            Gg3.i(obj);
            objA = obj;
        }
        C2482Xw0 c2482Xw0 = (C2482Xw0) objA;
        if (arrayList.isEmpty() && c2482Xw0 == null) {
            int[] iArr = C2962ax0.c;
            if (!c2962ax0.f()) {
                return C2066Tw0.a;
            }
            AbstractC3806e6.c("IMAGE edit: the OpenRouter key is saved but could not be opened (no unlock)");
            AH2 ah2 = (AH2) C7833t8.c.getValue();
            if (ah2 instanceof C9214yH2) {
                str = "saved key nahi khul pa rahi — Settings → Voice engine me apni key ek baar dobara daalo";
            } else if (ah2 instanceof C8946xH2) {
                int iC = AbstractC0094Ax.C(((C8946xH2) ah2).a);
                if (iC == 0) {
                    str = "is phone pe active licence nahi hai";
                } else if (iC == 1) {
                    str = "ye licence ya phone block kiya gaya hai";
                } else if (iC == 2) {
                    str = "hamara server abhi iske liye taiyaar nahi hai — phone me koi dikkat nahi";
                } else if (iC == 3) {
                    str = "phone ki date ya time galat hai — Settings > Date & time theek karo";
                } else if (iC == 4) {
                    str = "app aur server ka version mel nahi kha raha — app update karke dekho";
                } else {
                    if (iC != 5) {
                        throw new C6288nN();
                    }
                    str = "server ne abhi request nahi maani — thodi der me dobara try karo";
                }
            } else if (ah2 instanceof C9482zH2) {
                int iC2 = AbstractC0094Ax.C(((C9482zH2) ah2).a);
                if (iC2 == 0) {
                    str = "server tak nahi pahunch paaye — internet dekh kar dobara try karo";
                } else if (iC2 == 1) {
                    str = "server abhi busy hai — ek minute me dobara try karo";
                } else {
                    if (iC2 != 2) {
                        throw new C6288nN();
                    }
                    str = "hamare server me abhi dikkat hai — thodi der me dobara try karo";
                }
            } else {
                if (!ah2.equals(C8678wH2.a)) {
                    throw new C6288nN();
                }
                str = "server se abhi jawab nahi aaya — thodi der me dobara try karo";
            }
            return new C1962Sw0(6, "OpenRouter key abhi nahi khul paayi: ".concat(str));
        }
        C2378Ww0 c2378Ww0 = this.X;
        String str3 = (String) c2378Ww0.b.getValue();
        String strH = AbstractC1329Mu.h("Edit the attached photo as described below and return the edited image. Keep everything that is not mentioned exactly as it is: the same people, faces, pose and framing.\nEdit: ", AbstractC5868ln2.s0(str2).toString());
        File file = AbstractC3806e6.a;
        int length = c2378Ww0.a.length / 1024;
        int size = arrayList.size();
        boolean z = c2482Xw0 != null;
        StringBuilder sbK = AbstractC1329Mu.k(length, size, "IMAGE edit own upload=", "KB gemini=", " openrouter=");
        sbK.append(z);
        AbstractC3806e6.c(sbK.toString());
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it4.hasNext();
            EnumC5638kx0 enumC5638kx1 = EnumC5638kx0.P;
            EnumC5638kx0 enumC5638kx2 = EnumC5638kx0.O;
            if (!zHasNext) {
                EnumC5638kx0 enumC5638kx3 = EnumC5638kx0.R;
                if (c2482Xw0 != null) {
                    try {
                        nu1 = C2962ax0.b(c2962ax0, c2482Xw0, strH, str3);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Throwable thA = OU1.a(nu1);
                    if (thA != null) {
                        String message = thA.getMessage();
                        if (message == null) {
                            message = thA.getClass().getSimpleName();
                        }
                        nu1 = new C3230bx0(message, enumC5638kx3);
                    }
                    AbstractC3764dx0 abstractC3764dx0 = (AbstractC3764dx0) nu1;
                    if (abstractC3764dx0 instanceof C3497cx0) {
                        File file2 = AbstractC3806e6.a;
                        byte[] bArr = ((C3497cx0) abstractC3764dx0).a;
                        AbstractC3806e6.c("IMAGE edit ok via openrouter bytes=" + bArr.length);
                        return new C2170Uw0("OpenRouter", bArr);
                    }
                    if (abstractC3764dx0 instanceof C3230bx0) {
                        File file3 = AbstractC3806e6.a;
                        C3230bx0 c3230bx1 = (C3230bx0) abstractC3764dx0;
                        int[] iArr2 = C2962ax0.c;
                        c2962ax0.getClass();
                        EnumC5638kx0 enumC5638kx4 = c3230bx1.b;
                        AbstractC3806e6.c("IMAGE edit openrouter -> " + enumC5638kx4 + " " + (enumC5638kx4 != enumC5638kx2 ? AbstractC5868ln2.p0(100, c3230bx1.a) : ""));
                        arrayList2.add(new C5911ly1("OpenRouter", abstractC3764dx0));
                    }
                }
                int[] iArr3 = C2962ax0.c;
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(((C3230bx0) ((C5911ly1) it5.next()).P).b);
                }
                if (arrayList3.isEmpty()) {
                    i = 1;
                } else if (!arrayList3.isEmpty()) {
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        if (((EnumC5638kx0) it6.next()) == enumC5638kx2) {
                            i = 3;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            if (((EnumC5638kx0) it3.next()) == enumC5638kx3) {
                                i = 6;
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            i = 4;
                        } else {
                            it = arrayList3.iterator();
                            while (it.hasNext()) {
                                if (((EnumC5638kx0) it.next()) == enumC5638kx1) {
                                    if (!arrayList3.isEmpty()) {
                                        it2 = arrayList3.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (((EnumC5638kx0) it2.next()) == EnumC5638kx0.Q) {
                                                    break;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    i = 5;
                                }
                            }
                            i = 4;
                        }
                    } else if (arrayList3.isEmpty()) {
                        i = 4;
                    } else {
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (((EnumC5638kx0) it.next()) == enumC5638kx1) {
                                if (!arrayList3.isEmpty()) {
                                    it2 = arrayList3.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (((EnumC5638kx0) it2.next()) == EnumC5638kx0.Q) {
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                }
                                i = 5;
                            }
                        }
                        i = 4;
                    }
                } else if (arrayList3.isEmpty()) {
                    it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        if (((EnumC5638kx0) it3.next()) == enumC5638kx3) {
                            i = 6;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        i = 4;
                    } else {
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (((EnumC5638kx0) it.next()) == enumC5638kx1) {
                                if (!arrayList3.isEmpty()) {
                                    it2 = arrayList3.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (((EnumC5638kx0) it2.next()) == EnumC5638kx0.Q) {
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                }
                                i = 5;
                            }
                        }
                        i = 4;
                    }
                } else if (arrayList3.isEmpty()) {
                    i = 4;
                } else {
                    it = arrayList3.iterator();
                    while (it.hasNext()) {
                        if (((EnumC5638kx0) it.next()) == enumC5638kx1) {
                            if (!arrayList3.isEmpty()) {
                                it2 = arrayList3.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((EnumC5638kx0) it2.next()) == EnumC5638kx0.Q) {
                                            break;
                                        }
                                    }
                                }
                            }
                            i = 5;
                        }
                    }
                    i = 4;
                }
                return new C1962Sw0(i, AbstractC6552oM.Q(arrayList2, "; ", null, null, C0283Cs0.Y, 30));
            }
            C0615Fx0 c0615Fx0 = (C0615Fx0) it4.next();
            C6174mx0 c6174mx0 = c2962ax0.a;
            c6174mx0.getClass();
            String str4 = c0615Fx0.a;
            long jB = C6174mx0.b(str4);
            if (jB > 0) {
                enumC5638kx0 = enumC5638kx2;
                c3230bx0 = new C3230bx0(AbstractC2951au1.f(jB / ((long) 1000), "rate limit (", "s baaki)"), enumC5638kx1);
            } else {
                enumC5638kx0 = enumC5638kx2;
                try {
                    nu2 = c6174mx0.g(c0615Fx0, strH, null, new YJ1(str3, 10));
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Throwable thA2 = OU1.a(nu2);
                if (thA2 != null) {
                    String message2 = thA2.getMessage();
                    if (message2 == null) {
                        message2 = thA2.getClass().getSimpleName();
                    }
                    nu2 = new C4032ex0(message2, false);
                }
                AbstractC4568gx0 abstractC4568gx0 = (AbstractC4568gx0) nu2;
                if (abstractC4568gx0 instanceof C4300fx0) {
                    c3230bx0 = new C3497cx0(((C4300fx0) abstractC4568gx0).a);
                } else {
                    if (!(abstractC4568gx0 instanceof C4032ex0)) {
                        throw new C6288nN();
                    }
                    C4032ex0 c4032ex0 = (C4032ex0) abstractC4568gx0;
                    boolean z2 = c4032ex0.b;
                    if (z2) {
                        C6174mx0.d.put(str4, Long.valueOf(System.currentTimeMillis() + 90000));
                    }
                    if (!z2) {
                        enumC5638kx1 = c4032ex0.c;
                    }
                    c3230bx0 = new C3230bx0(c4032ex0.a, enumC5638kx1);
                }
            }
            boolean z3 = c3230bx0 instanceof C3497cx0;
            String str5 = c0615Fx0.b;
            if (z3) {
                File file4 = AbstractC3806e6.a;
                byte[] bArr2 = ((C3497cx0) c3230bx0).a;
                AbstractC3806e6.c("IMAGE edit ok via gemini bytes=" + bArr2.length);
                return new C2170Uw0(str5, bArr2);
            }
            if (c3230bx0 instanceof C3230bx0) {
                File file5 = AbstractC3806e6.a;
                C3230bx0 c3230bx2 = (C3230bx0) c3230bx0;
                EnumC5638kx0 enumC5638kx5 = c3230bx2.b;
                AbstractC3806e6.c("IMAGE edit gemini -> " + enumC5638kx5 + " " + (enumC5638kx5 != enumC5638kx0 ? AbstractC5868ln2.p0(100, c3230bx2.a) : ""));
                arrayList2.add(new C5911ly1(str5, c3230bx0));
            }
        }
    }
}
