package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: fU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4176fU1 {
    public final WU a;
    public final C2240Vn2 b;
    public final S12 c;
    public final C4503gh1 d;
    public final InterfaceC0555Fi0 e;
    public final InterfaceC0139Bi0 f;
    public final InterfaceC0659Gi0 g;
    public C2020Tk2 h;
    public volatile String i;

    public C4176fU1(C3639dU c3639dU, C2240Vn2 c2240Vn2, S12 s12, C4503gh1 c4503gh1, N71 n71, C11 c11, C8098u71 c8098u71) {
        this.a = c3639dU;
        this.b = c2240Vn2;
        this.c = s12;
        this.d = c4503gh1;
        this.e = n71;
        this.f = c11;
        this.g = c8098u71;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0200  */
    /* JADX WARN: Code duplicated, block: B:61:0x0215  */
    /* JADX WARN: Code duplicated, block: B:62:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x0241  */
    /* JADX WARN: Code duplicated, block: B:70:0x026b A[LOOP:0: B:68:0x0263->B:70:0x026b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0295 A[LOOP:1: B:72:0x028f->B:74:0x0295, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x02af A[LOOP:2: B:76:0x02a9->B:78:0x02af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x01bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0241, please report this as an issue */
    public static final Object a(C4176fU1 c4176fU1, String str, boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C3106bU1 c3106bU1;
        boolean z2;
        Object objF;
        VT1 vt1;
        String str2;
        List list;
        boolean z3;
        Object objG;
        C4176fU1 c4176fU2;
        boolean z4;
        String str3;
        VT1 vt2;
        ArrayList arrayList;
        VT1 vt3;
        String str4;
        C4176fU1 c4176fU3;
        List<C0223Cd0> list2;
        String str5;
        VT1 vt4;
        List list3;
        Object obj;
        List list4;
        Object objG2;
        List list5;
        Object objG3;
        String string;
        StringBuilder sb;
        ArrayList arrayList2;
        Iterator it;
        C4176fU1 c4176fU4 = c4176fU1;
        boolean z5 = z;
        c4176fU1.getClass();
        if (interfaceC4174fU instanceof C3106bU1) {
            c3106bU1 = (C3106bU1) interfaceC4174fU;
            int i = c3106bU1.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3106bU1.Z = i - Integer.MIN_VALUE;
            } else {
                c3106bU1 = new C3106bU1(c4176fU4, interfaceC4174fU);
            }
        } else {
            c3106bU1 = new C3106bU1(c4176fU4, interfaceC4174fU);
        }
        C3106bU1 c3106bU2 = c3106bU1;
        Object obj2 = c3106bU2.X;
        XU xu = XU.O;
        int i2 = c3106bU2.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z6 = c3106bU2.W;
                VT1 vt5 = c3106bU2.T;
                str2 = c3106bU2.S;
                C4176fU1 c4176fU5 = c3106bU2.R;
                Gg3.i(obj2);
                z5 = z6;
                c4176fU4 = c4176fU5;
                vt1 = vt5;
                objF = obj2;
                z2 = true;
            } else if (i2 == 2) {
                z4 = c3106bU2.W;
                list = c3106bU2.U;
                vt2 = c3106bU2.T;
                str3 = c3106bU2.S;
                C4176fU1 c4176fU6 = c3106bU2.R;
                Gg3.i(obj2);
                c4176fU2 = c4176fU6;
                objG = obj2;
                z2 = true;
                z3 = false;
                arrayList = new ArrayList((Collection) objG);
                if (!z4 && AbstractC8746wY2.j(c4176fU2.a) && (arrayList.isEmpty() ^ z2)) {
                    c3106bU2.R = c4176fU2;
                    c3106bU2.S = str3;
                    c3106bU2.T = vt2;
                    c3106bU2.U = list;
                    c3106bU2.V = arrayList;
                    c3106bU2.Z = 3;
                    Object objC = c4176fU2.c(str3, arrayList, c3106bU2);
                    if (objC == xu) {
                        return xu;
                    }
                    str5 = str3;
                    vt4 = vt2;
                    list3 = list;
                    obj = objC;
                    list2 = arrayList;
                    list4 = (List) obj;
                    if (list4.isEmpty() ^ z2) {
                        c4176fU2.f.k("Kuch cheezein missing thi — " + list4.size() + " aur dekh rahi hoon…");
                        c4176fU2.d.k(vt4.a, AbstractC6552oM.c0(list4, list3));
                        String str6 = vt4.a;
                        c3106bU2.R = c4176fU2;
                        c3106bU2.S = str5;
                        c3106bU2.T = vt4;
                        c3106bU2.U = list2;
                        c3106bU2.V = list2;
                        c3106bU2.Z = 4;
                        objG2 = F63.g(new YT1(list4, c4176fU2, str6, null), c3106bU2);
                        if (objG2 == xu) {
                            return xu;
                        }
                        list5 = list2;
                        AbstractC8159uM.u((Iterable) objG2, list2);
                        list2 = list5;
                    }
                    vt3 = vt4;
                    str4 = str5;
                    c4176fU3 = c4176fU2;
                } else {
                    vt3 = vt2;
                    str4 = str3;
                    c4176fU3 = c4176fU2;
                    list2 = arrayList;
                }
                if (list2.isEmpty()) {
                    c4176fU3.d(vt3.a, str4, "Is topic pe kuch bhi useful nahi mila — internet check karo ya topic thoda alag likho.", z3);
                    return UG2.a;
                }
                c4176fU3.f.k("Report likh rahi hoon…");
                c3106bU2.R = c4176fU3;
                c3106bU2.S = str4;
                c3106bU2.T = vt3;
                c3106bU2.U = list2;
                c3106bU2.V = null;
                c3106bU2.Z = 5;
                objG3 = c4176fU3.g(str4, list2, c3106bU2);
                if (objG3 == xu) {
                    return xu;
                }
            } else if (i2 == 3) {
                list2 = c3106bU2.V;
                List list6 = c3106bU2.U;
                VT1 vt6 = c3106bU2.T;
                String str7 = c3106bU2.S;
                C4176fU1 c4176fU7 = c3106bU2.R;
                Gg3.i(obj2);
                c4176fU2 = c4176fU7;
                str5 = str7;
                vt4 = vt6;
                list3 = list6;
                obj = obj2;
                z2 = true;
                z3 = false;
                list4 = (List) obj;
                if (list4.isEmpty() ^ z2) {
                    c4176fU2.f.k("Kuch cheezein missing thi — " + list4.size() + " aur dekh rahi hoon…");
                    c4176fU2.d.k(vt4.a, AbstractC6552oM.c0(list4, list3));
                    String str8 = vt4.a;
                    c3106bU2.R = c4176fU2;
                    c3106bU2.S = str5;
                    c3106bU2.T = vt4;
                    c3106bU2.U = list2;
                    c3106bU2.V = list2;
                    c3106bU2.Z = 4;
                    objG2 = F63.g(new YT1(list4, c4176fU2, str8, null), c3106bU2);
                    if (objG2 == xu) {
                        return xu;
                    }
                    list5 = list2;
                    AbstractC8159uM.u((Iterable) objG2, list2);
                    list2 = list5;
                }
                vt3 = vt4;
                str4 = str5;
                c4176fU3 = c4176fU2;
                if (list2.isEmpty()) {
                    c4176fU3.d(vt3.a, str4, "Is topic pe kuch bhi useful nahi mila — internet check karo ya topic thoda alag likho.", z3);
                    return UG2.a;
                }
                c4176fU3.f.k("Report likh rahi hoon…");
                c3106bU2.R = c4176fU3;
                c3106bU2.S = str4;
                c3106bU2.T = vt3;
                c3106bU2.U = list2;
                c3106bU2.V = null;
                c3106bU2.Z = 5;
                objG3 = c4176fU3.g(str4, list2, c3106bU2);
                if (objG3 == xu) {
                    return xu;
                }
            } else if (i2 == 4) {
                list2 = c3106bU2.V;
                List list7 = c3106bU2.U;
                VT1 vt7 = c3106bU2.T;
                String str9 = c3106bU2.S;
                C4176fU1 c4176fU8 = c3106bU2.R;
                Gg3.i(obj2);
                c4176fU2 = c4176fU8;
                str5 = str9;
                vt4 = vt7;
                list5 = list7;
                objG2 = obj2;
                z2 = true;
                z3 = false;
                AbstractC8159uM.u((Iterable) objG2, list2);
                list2 = list5;
                vt3 = vt4;
                str4 = str5;
                c4176fU3 = c4176fU2;
                if (list2.isEmpty()) {
                    c4176fU3.d(vt3.a, str4, "Is topic pe kuch bhi useful nahi mila — internet check karo ya topic thoda alag likho.", z3);
                    return UG2.a;
                }
                c4176fU3.f.k("Report likh rahi hoon…");
                c3106bU2.R = c4176fU3;
                c3106bU2.S = str4;
                c3106bU2.T = vt3;
                c3106bU2.U = list2;
                c3106bU2.V = null;
                c3106bU2.Z = 5;
                objG3 = c4176fU3.g(str4, list2, c3106bU2);
                if (objG3 == xu) {
                    return xu;
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = c3106bU2.U;
                vt3 = c3106bU2.T;
                str4 = c3106bU2.S;
                c4176fU3 = c3106bU2.R;
                Gg3.i(obj2);
                objG3 = obj2;
                z2 = true;
            }
            string = (String) objG3;
            if (string == null) {
                c4176fU3.getClass();
                sb = new StringBuilder();
                sb.append("# " + str4 + "\n\n");
                for (C0223Cd0 c0223Cd0 : list2) {
                    AbstractC2951au1.i("## ", c0223Cd0.a, "\n", sb);
                    sb.append(c0223Cd0.b);
                    sb.append("\n\n");
                }
                sb.append("## Sources\n");
                arrayList2 = new ArrayList();
                it = list2.iterator();
                while (it.hasNext()) {
                    AbstractC8159uM.u(((C0223Cd0) it.next()).c, arrayList2);
                }
                for (String str10 : AbstractC6552oM.C(arrayList2)) {
                    sb.append("- ");
                    sb.append(str10);
                    sb.append("\n");
                }
                string = sb.toString();
            }
            c4176fU3.d(vt3.a, str4, string, z2);
            return UG2.a;
        }
        Gg3.i(obj2);
        C4503gh1 c4503gh1 = c4176fU4.d;
        synchronized (c4503gh1) {
            try {
                try {
                    c4503gh1.c();
                    String string2 = UUID.randomUUID().toString();
                    Q50 q50 = Q50.O;
                    VT1 vt8 = new VT1(string2, str, "running", q50, q50, "", System.currentTimeMillis(), null);
                    C2544Yl2 c2544Yl2 = c4503gh1.d;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, vt8);
                    c4503gh1.h();
                    c4176fU4.i = string2;
                    c4176fU4.f.k("Research plan bana rahi hoon…");
                    c3106bU2.R = c4176fU4;
                    c3106bU2.S = str;
                    c3106bU2.T = vt8;
                    c3106bU2.W = z5;
                    z2 = true;
                    c3106bU2.Z = 1;
                    objF = c4176fU4.f(c3106bU2, str, z5);
                    if (objF == xu) {
                        return xu;
                    }
                    vt1 = vt8;
                    str2 = str;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
        list = (List) objF;
        if (list.isEmpty()) {
            c4176fU4.d(vt1.a, str2, "Is topic ko sawaalon me tod nahi paayi — dobara try karo.", false);
            return UG2.a;
        }
        z3 = false;
        c4176fU4.d.k(vt1.a, list);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("==== RESEARCH: " + str2 + "\nQUESTIONS: " + list);
        c4176fU4.f.k(list.size() + " sawaalon pe kaam chalu…");
        String str11 = vt1.a;
        c3106bU2.R = c4176fU4;
        c3106bU2.S = str2;
        c3106bU2.T = vt1;
        c3106bU2.U = list;
        c3106bU2.W = z5;
        c3106bU2.Z = 2;
        objG = F63.g(new YT1(list, c4176fU4, str11, null), c3106bU2);
        if (objG == xu) {
            return xu;
        }
        c4176fU2 = c4176fU4;
        z4 = z5;
        VT1 vt9 = vt1;
        str3 = str2;
        vt2 = vt9;
        arrayList = new ArrayList((Collection) objG);
        if (!z4) {
        }
        vt3 = vt2;
        str4 = str3;
        c4176fU3 = c4176fU2;
        list2 = arrayList;
        if (list2.isEmpty()) {
            c4176fU3.d(vt3.a, str4, "Is topic pe kuch bhi useful nahi mila — internet check karo ya topic thoda alag likho.", z3);
            return UG2.a;
        }
        c4176fU3.f.k("Report likh rahi hoon…");
        c3106bU2.R = c4176fU3;
        c3106bU2.S = str4;
        c3106bU2.T = vt3;
        c3106bU2.U = list2;
        c3106bU2.V = null;
        c3106bU2.Z = 5;
        objG3 = c4176fU3.g(str4, list2, c3106bU2);
        if (objG3 == xu) {
            return xu;
        }
        string = (String) objG3;
        if (string == null) {
            c4176fU3.getClass();
            sb = new StringBuilder();
            sb.append("# " + str4 + "\n\n");
            while (r6.hasNext()) {
                AbstractC2951au1.i("## ", c0223Cd0.a, "\n", sb);
                sb.append(c0223Cd0.b);
                sb.append("\n\n");
            }
            sb.append("## Sources\n");
            arrayList2 = new ArrayList();
            it = list2.iterator();
            while (it.hasNext()) {
                AbstractC8159uM.u(((C0223Cd0) it.next()).c, arrayList2);
            }
            while (r0.hasNext()) {
                sb.append("- ");
                sb.append(str10);
                sb.append("\n");
            }
            string = sb.toString();
        }
        c4176fU3.d(vt3.a, str4, string, z2);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e7 -> B:37:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.C4176fU1 r19, java.lang.String r20, defpackage.InterfaceC4174fU r21) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4176fU1.b(fU1, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        ZT1 zt1;
        if (interfaceC4174fU instanceof ZT1) {
            zt1 = (ZT1) interfaceC4174fU;
            int i = zt1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                zt1.T = i - Integer.MIN_VALUE;
            } else {
                zt1 = new ZT1(this, interfaceC4174fU);
            }
        } else {
            zt1 = new ZT1(this, interfaceC4174fU);
        }
        Object objQ = zt1.R;
        XU xu = XU.O;
        int i2 = zt1.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            String strF = AbstractC6079mb1.f("TOPIC: ", str, "\n\nWHAT WE ALREADY KNOW:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, FI1.o0, 30), "\n\nWhat important angles are still missing? Reply with ONLY a JSON array of at most 2 new questions, or [] if the picture is complete.");
            zt1.T = 1;
            objQ = C2240Vn2.q(this.b, "You review research for gaps. Given what is already known, name only the genuinely important missing angles. Prefer [] over a weak question. Reply with ONLY a JSON array of strings.", strF, zt1);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        List listF = B52.f((String) objQ);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((String) obj).length() > 5) {
                arrayList3.add(obj);
            }
        }
        return AbstractC6552oM.l0(arrayList3, 2);
    }

    public final void d(String str, String str2, String str3, boolean z) {
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("RESEARCH FINISH success=" + z + ": " + AbstractC5868ln2.p0(200, str3));
        this.d.d(str, z ? "done" : "failed", str3);
        this.i = null;
        this.g.i(Boolean.valueOf(z), str2, str3);
    }

    public final boolean e() {
        C2020Tk2 c2020Tk2 = this.h;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C2838aU1 c2838aU1;
        if (interfaceC4174fU instanceof C2838aU1) {
            c2838aU1 = (C2838aU1) interfaceC4174fU;
            int i = c2838aU1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2838aU1.T = i - Integer.MIN_VALUE;
            } else {
                c2838aU1 = new C2838aU1(this, interfaceC4174fU);
            }
        } else {
            c2838aU1 = new C2838aU1(this, interfaceC4174fU);
        }
        Object objQ = c2838aU1.R;
        XU xu = XU.O;
        int i2 = c2838aU1.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            String strF = AbstractC6079mb1.f("Topic: ", str, "\n\nBreak this into ", z ? "5-6" : "3-4", " independent research questions. Reply with ONLY a JSON array of strings.");
            c2838aU1.T = 1;
            objQ = C2240Vn2.q(this.b, "You plan research. Split a topic into INDEPENDENT questions that can each be answered by its own web search — no question may depend on another's answer. Cover different angles (what/how, current state, numbers, criticism, practical impact). Keep each question short and searchable in English. Reply with ONLY a JSON array of strings, no prose, no markdown.", strF, c2838aU1);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        List listF = B52.f((String) objQ);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 5) {
                arrayList2.add(obj);
            }
        }
        return AbstractC6552oM.l0(arrayList2, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, List list, InterfaceC4174fU interfaceC4174fU) {
        C3641dU1 c3641dU1;
        String string;
        if (interfaceC4174fU instanceof C3641dU1) {
            c3641dU1 = (C3641dU1) interfaceC4174fU;
            int i = c3641dU1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3641dU1.T = i - Integer.MIN_VALUE;
            } else {
                c3641dU1 = new C3641dU1(this, interfaceC4174fU);
            }
        } else {
            c3641dU1 = new C3641dU1(this, interfaceC4174fU);
        }
        Object objQ = c3641dU1.R;
        XU xu = XU.O;
        int i2 = c3641dU1.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            String strJ = AbstractC1258Mc0.j("TOPIC: ", str, "\n\nFINDINGS:\n", AbstractC6552oM.Q(list, "\n\n", null, null, FI1.p0, 30));
            c3641dU1.T = 1;
            objQ = C2240Vn2.q(this.b, "You are Maya writing up her research for her user. Produce a report in this exact board-script format, nothing else:\n  '# <topic>' as the first line\n  '## <section>' for each theme\n  '- <point>' for findings, one per line\n  '---' before the final section\n  '## Sources' then '- <url>' lines\nRules: write the POINTS in simple Hinglish (Roman script) like you're explaining to a friend — but keep names, numbers and technical terms in English. Lead with what actually matters. Say honestly where evidence was thin. No LaTeX, no markdown bold, no emoji. Keep it under 40 lines.", strJ, c3641dU1);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        String str2 = (String) objQ;
        if (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null || AbstractC8011tn2.o(string)) {
            return null;
        }
        return string;
    }
}
