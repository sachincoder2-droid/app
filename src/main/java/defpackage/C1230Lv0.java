package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Lv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1230Lv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public long T;
    public Object U;
    public Object V;
    public String W;
    public C4696hQ1 X;
    public Object Y;
    public Object Z;
    public C1750Qv0 a0;
    public String b0;
    public Set c0;
    public int d0;
    public int e0;
    public final /* synthetic */ C1750Qv0 f0;
    public final /* synthetic */ String g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Long i0;
    public final /* synthetic */ Set j0;
    public final /* synthetic */ int k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230Lv0(C1750Qv0 c1750Qv0, String str, boolean z, Long l, Set set, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.f0 = c1750Qv0;
        this.g0 = str;
        this.h0 = z;
        this.i0 = l;
        this.j0 = set;
        this.k0 = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1230Lv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1230Lv0(this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0339  */
    /* JADX WARN: Code duplicated, block: B:131:0x0362 A[Catch: all -> 0x032f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x032f, blocks: (B:103:0x02a5, B:105:0x02bc, B:107:0x02c6, B:108:0x02ca, B:110:0x02cf, B:118:0x0304, B:120:0x030f, B:126:0x033f, B:127:0x0354, B:131:0x0362, B:111:0x02d9, B:113:0x02e4, B:115:0x02ec, B:116:0x02f2, B:117:0x02f5), top: B:179:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x037b  */
    /* JADX WARN: Code duplicated, block: B:138:0x038a  */
    /* JADX WARN: Code duplicated, block: B:139:0x038b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0397  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b7 A[Catch: all -> 0x0392, TryCatch #0 {all -> 0x0392, blocks: (B:136:0x037d, B:143:0x0399, B:144:0x03a4, B:146:0x03b7, B:148:0x03c0, B:151:0x03e0, B:153:0x0455), top: B:167:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:147:0x03be  */
    /* JADX WARN: Code duplicated, block: B:153:0x0455 A[Catch: all -> 0x0392, TRY_LEAVE, TryCatch #0 {all -> 0x0392, blocks: (B:136:0x037d, B:143:0x0399, B:144:0x03a4, B:146:0x03b7, B:148:0x03c0, B:151:0x03e0, B:153:0x0455), top: B:167:0x037d }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0488  */
    /* JADX WARN: Code duplicated, block: B:157:0x048b  */
    /* JADX WARN: Code duplicated, block: B:173:0x035a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x036a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x021f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0274 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x0275  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        long jNanoTime;
        C1750Qv0 c1750Qv0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        long j;
        C5766lQ1 c5766lQ1;
        C5766lQ1 c5766lQ2;
        C4696hQ1 c4696hQ1;
        C5766lQ1 c5766lQ3;
        C4696hQ1 c4696hQ2;
        long j2;
        String str;
        long jNanoTime2;
        float[] fArr;
        String str2;
        VX vx;
        Object objQ;
        C5766lQ1 c5766lQ4;
        long j3;
        Object objW;
        VX vx2;
        float[] fArr2;
        C5766lQ1 c5766lQ5;
        C5498kQ1 c5498kQ1;
        C1750Qv0 c1750Qv1;
        C0772Hk1 c0772Hk1;
        String str3;
        Set set;
        int i;
        C5766lQ1 c5766lQ6;
        String str4;
        String str5;
        C5766lQ1 c5766lQ7;
        long j4;
        C5498kQ1 c5498kQ2;
        int i2;
        Object obj2;
        C5181jE0 c5181jE0;
        VX vx3;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C4696hQ1 c4696hQ3;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        long j5;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        Map mapD;
        Object obj3;
        String str6;
        HashMap map;
        ArrayList arrayList;
        Iterator it;
        InterfaceC0460Ek1 interfaceC0460Ek5;
        Q12 q12D;
        double d;
        String str7;
        C8845wv0 c8845wv0;
        long j6;
        InterfaceC0460Ek1 interfaceC0460Ek6;
        InterfaceC0460Ek1 interfaceC0460Ek7;
        Double d2;
        Double d3;
        double dDoubleValue;
        int i3;
        double[] dArr;
        XU xu = XU.O;
        int i4 = this.e0;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    jNanoTime = this.S;
                    c1750Qv0 = (C1750Qv0) this.V;
                    InterfaceC0460Ek1 interfaceC0460Ek8 = (InterfaceC0460Ek1) this.U;
                    Gg3.i(obj);
                    interfaceC0460Ek1 = interfaceC0460Ek8;
                } else if (i4 == 2) {
                    j3 = this.T;
                    j = this.S;
                    C5766lQ1 c5766lQ8 = (C5766lQ1) this.Z;
                    VX vx4 = (VX) this.Y;
                    C4696hQ1 c4696hQ4 = this.X;
                    String str8 = this.W;
                    c5766lQ4 = (C5766lQ1) this.V;
                    c5766lQ1 = (C5766lQ1) this.U;
                    Gg3.i(obj);
                    str2 = str8;
                    c4696hQ1 = c4696hQ4;
                    c5766lQ2 = c5766lQ8;
                    objW = obj;
                    vx2 = vx4;
                    fArr2 = (float[]) objW;
                    obj2 = vx2;
                    jNanoTime2 = j3;
                    c5766lQ2.O = fArr2;
                    if (c5766lQ4.O == null) {
                        c5181jE0 = (C5181jE0) obj2;
                        if (!c5181jE0.h0()) {
                            c4696hQ1.O = true;
                            str2 = "late";
                            c5181jE0.U(new B8(this.f0, Rg3.m(jNanoTime2), System.nanoTime()));
                        }
                    }
                    c5766lQ2 = c5766lQ4;
                    long jM = Rg3.m(jNanoTime2);
                    if (c5766lQ2.O == null) {
                        c5766lQ1.O = O12.KEYWORD;
                    }
                    this.f0.n();
                    str = str2;
                    c5766lQ3 = c5766lQ2;
                    j2 = jM;
                    c4696hQ2 = c4696hQ1;
                    c5766lQ5 = c5766lQ1;
                    c5498kQ1 = new C5498kQ1();
                    c5498kQ1.O = -1L;
                    c1750Qv1 = this.f0;
                    c0772Hk1 = c1750Qv1.j;
                    str3 = this.g0;
                    set = this.j0;
                    i = this.k0;
                    this.U = c5766lQ5;
                    this.V = c5766lQ3;
                    this.W = str;
                    this.X = c4696hQ2;
                    this.Y = c5498kQ1;
                    this.Z = c0772Hk1;
                    this.a0 = c1750Qv1;
                    this.b0 = str3;
                    c5766lQ6 = c5766lQ3;
                    this.c0 = set;
                    this.S = j;
                    this.T = j2;
                    this.d0 = i;
                    this.e0 = 4;
                    str4 = str;
                    if (c0772Hk1.d(this, null) == xu) {
                        return xu;
                    }
                    str5 = str4;
                    c5766lQ7 = c5766lQ6;
                    j4 = j;
                    c5498kQ2 = c5498kQ1;
                    i2 = i;
                    interfaceC0460Ek2 = c0772Hk1;
                } else if (i4 == 3) {
                    j3 = this.T;
                    j = this.S;
                    C5766lQ1 c5766lQ9 = (C5766lQ1) this.Z;
                    VX vx5 = (VX) this.Y;
                    C4696hQ1 c4696hQ5 = this.X;
                    String str9 = this.W;
                    c5766lQ4 = (C5766lQ1) this.V;
                    c5766lQ1 = (C5766lQ1) this.U;
                    Gg3.i(obj);
                    str2 = str9;
                    c4696hQ1 = c4696hQ5;
                    c5766lQ2 = c5766lQ9;
                    objQ = obj;
                    vx3 = vx5;
                    fArr2 = (float[]) objQ;
                    obj2 = vx3;
                    jNanoTime2 = j3;
                    c5766lQ2.O = fArr2;
                    if (c5766lQ4.O == null) {
                        c5181jE0 = (C5181jE0) obj2;
                        if (!c5181jE0.h0()) {
                            c4696hQ1.O = true;
                            str2 = "late";
                            c5181jE0.U(new B8(this.f0, Rg3.m(jNanoTime2), System.nanoTime()));
                        }
                    }
                    c5766lQ2 = c5766lQ4;
                    long jM2 = Rg3.m(jNanoTime2);
                    if (c5766lQ2.O == null) {
                        c5766lQ1.O = O12.KEYWORD;
                    }
                    this.f0.n();
                    str = str2;
                    c5766lQ3 = c5766lQ2;
                    j2 = jM2;
                    c4696hQ2 = c4696hQ1;
                    c5766lQ5 = c5766lQ1;
                    c5498kQ1 = new C5498kQ1();
                    c5498kQ1.O = -1L;
                    c1750Qv1 = this.f0;
                    c0772Hk1 = c1750Qv1.j;
                    str3 = this.g0;
                    set = this.j0;
                    i = this.k0;
                    this.U = c5766lQ5;
                    this.V = c5766lQ3;
                    this.W = str;
                    this.X = c4696hQ2;
                    this.Y = c5498kQ1;
                    this.Z = c0772Hk1;
                    this.a0 = c1750Qv1;
                    this.b0 = str3;
                    c5766lQ6 = c5766lQ3;
                    this.c0 = set;
                    this.S = j;
                    this.T = j2;
                    this.d0 = i;
                    this.e0 = 4;
                    str4 = str;
                    if (c0772Hk1.d(this, null) == xu) {
                        return xu;
                    }
                    str5 = str4;
                    c5766lQ7 = c5766lQ6;
                    j4 = j;
                    c5498kQ2 = c5498kQ1;
                    i2 = i;
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = this.d0;
                    j2 = this.T;
                    long j7 = this.S;
                    set = this.c0;
                    str3 = this.b0;
                    c1750Qv1 = this.a0;
                    InterfaceC0460Ek1 interfaceC0460Ek9 = (InterfaceC0460Ek1) this.Z;
                    C5498kQ1 c5498kQ3 = (C5498kQ1) this.Y;
                    c4696hQ2 = this.X;
                    str5 = this.W;
                    c5766lQ7 = (C5766lQ1) this.V;
                    c5766lQ5 = (C5766lQ1) this.U;
                    Gg3.i(obj);
                    j4 = j7;
                    c5498kQ2 = c5498kQ3;
                    i2 = i5;
                    interfaceC0460Ek2 = interfaceC0460Ek9;
                }
                c4696hQ3 = c4696hQ2;
                interfaceC0460Ek3 = interfaceC0460Ek2;
                j5 = j2;
                try {
                    long jNanoTime3 = System.nanoTime();
                    mapD = c1750Qv1.l.d(QA2.h(str3));
                    c5498kQ2.O = Rg3.m(jNanoTime3);
                    double[] dArr2 = {Double.NaN, Double.NaN};
                    C3869eK2 c3869eK2 = c1750Qv1.m;
                    obj3 = c5766lQ7.O;
                    if (obj3 != null || c3869eK2 == null) {
                        j5 = j5;
                        str6 = str5;
                        map = null;
                    } else {
                        try {
                            C5911ly1 c5911ly1B = c3869eK2.b((float[]) obj3);
                            long[] jArr = (long[]) c5911ly1B.O;
                            double[] dArr3 = (double[]) c5911ly1B.P;
                            double d4 = 0.0d;
                            int i6 = 0;
                            for (double d5 : dArr3) {
                                if (!Double.isNaN(d5)) {
                                    i6++;
                                    d4 += d5;
                                }
                            }
                            if (i6 == 0) {
                                dArr = new double[]{Double.NaN, Double.NaN};
                                i3 = 2;
                            } else {
                                double d6 = i6;
                                double d7 = d4 / d6;
                                double d8 = 0.0d;
                                for (double d9 : dArr3) {
                                    if (!Double.isNaN(d9)) {
                                        double d10 = d9 - d7;
                                        d8 = (d10 * d10) + d8;
                                    }
                                }
                                i3 = 2;
                                dArr = new double[]{d7, Math.sqrt(d8 / d6)};
                            }
                            map = new HashMap(jArr.length * i3);
                            int length = jArr.length;
                            int i7 = 0;
                            while (i7 < length) {
                                map.put(new Long(jArr[i7]), new Double(dArr3[i7]));
                                i7++;
                                str5 = str5;
                                jArr = jArr;
                                dArr3 = dArr3;
                            }
                            str6 = str5;
                            dArr2 = dArr;
                        } catch (Throwable th) {
                            th = th;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                        }
                    }
                    arrayList = new ArrayList(c1750Qv1.k.size());
                    it = c1750Qv1.k.values().iterator();
                    while (it.hasNext()) {
                        try {
                            c8845wv0 = (C8845wv0) it.next();
                            if (set != null || set.contains(c8845wv0.b)) {
                                Set set2 = set;
                                j6 = c8845wv0.a;
                                Iterator it2 = it;
                                EnumC5024ie1 enumC5024ie1 = c8845wv0.b;
                                String str10 = str6;
                                long j8 = c8845wv0.c;
                                if (map != null) {
                                    interfaceC0460Ek5 = interfaceC0460Ek3;
                                    try {
                                        d2 = (Double) map.get(new Long(j6));
                                        if (d2 == null) {
                                            interfaceC0460Ek6 = interfaceC0460Ek5;
                                        } else {
                                            interfaceC0460Ek7 = interfaceC0460Ek5;
                                        }
                                        double dDoubleValue2 = d2.doubleValue();
                                        d3 = (Double) mapD.get(new Long(c8845wv0.a));
                                        if (d3 != null) {
                                            dDoubleValue = d3.doubleValue();
                                        } else {
                                            dDoubleValue = 0.0d;
                                        }
                                        arrayList.add(new C1854Rv0(j6, enumC5024ie1, j8, dDoubleValue2, dDoubleValue));
                                        it = it2;
                                        str6 = str10;
                                        set = set2;
                                        interfaceC0460Ek3 = interfaceC0460Ek7;
                                        i2 = i2;
                                        map = map;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        interfaceC0460Ek4 = interfaceC0460Ek5;
                                        ((C0772Hk1) interfaceC0460Ek4).f(null);
                                        throw th;
                                    }
                                } else {
                                    interfaceC0460Ek6 = interfaceC0460Ek3;
                                }
                                d2 = new Double(Double.NaN);
                                interfaceC0460Ek7 = interfaceC0460Ek6;
                                double dDoubleValue3 = d2.doubleValue();
                                d3 = (Double) mapD.get(new Long(c8845wv0.a));
                                if (d3 != null) {
                                    dDoubleValue = d3.doubleValue();
                                } else {
                                    dDoubleValue = 0.0d;
                                }
                                arrayList.add(new C1854Rv0(j6, enumC5024ie1, j8, dDoubleValue3, dDoubleValue));
                                it = it2;
                                str6 = str10;
                                set = set2;
                                interfaceC0460Ek3 = interfaceC0460Ek7;
                                i2 = i2;
                                map = map;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC0460Ek5 = interfaceC0460Ek3;
                            interfaceC0460Ek4 = interfaceC0460Ek5;
                            ((C0772Hk1) interfaceC0460Ek4).f(null);
                            throw th;
                        }
                    }
                    String str11 = str6;
                    interfaceC0460Ek5 = interfaceC0460Ek3;
                    C2650Zm0 c2650Zm0 = new C2650Zm0(c1750Qv1, 5);
                    HashSet hashSet = SG0.a;
                    C5498kQ1 c5498kQ4 = c5498kQ2;
                    q12D = Xe3.d(arrayList, (O12) c5766lQ5.O, dArr2[0], dArr2[1], i2, c1750Qv1.t, SG0.c(str3, c1750Qv1.l.n.size(), new C3663da(1, c1750Qv1.l, C2561Yq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 7), false, c2650Zm0), SG0.c(str3, c1750Qv1.l.n.size(), new C3663da(1, c1750Qv1.l, C2561Yq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 6), true, c2650Zm0));
                    if (c4696hQ3.O) {
                        q12D = new Q12(q12D.a, q12D.b, q12D.c, q12D.d, q12D.e, q12D.f, true);
                    }
                    ((C0772Hk1) interfaceC0460Ek5).f(null);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.f0.d;
                    long jM3 = Rg3.m(j4);
                    long j9 = c5498kQ4.O;
                    int i8 = this.f0.s;
                    d = q12D.e;
                    if (Double.isNaN(d)) {
                        str7 = "na";
                    } else {
                        str7 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    }
                    boolean z = q12D.a;
                    String str12 = q12D.d.O;
                    int size = q12D.b.size();
                    int i9 = q12D.f;
                    StringBuilder sbA = AbstractC2868ab2.a(jM3, "MEMSEARCH query ms=", " kw_ms=");
                    sbA.append(j9);
                    PU1.h(sbA, " emb_ms=", j5, " qcache=");
                    NK.i(i8, str11, " n=", " top_z=", sbA);
                    sbA.append(str7);
                    sbA.append(" found=");
                    sbA.append(z);
                    sbA.append(" mode=");
                    NK.i(size, str12, " hits=", " pending=", sbA);
                    sbA.append(i9);
                    interfaceC0139Bi0.k(sbA.toString());
                    return q12D;
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                Gg3.i(obj);
                jNanoTime = System.nanoTime();
                c1750Qv0 = this.f0;
                C0772Hk1 c0772Hk2 = c1750Qv0.j;
                this.U = c0772Hk2;
                this.V = c1750Qv0;
                this.S = jNanoTime;
                this.e0 = 1;
                Object objD = c0772Hk2.d(this, null);
                interfaceC0460Ek1 = c0772Hk2;
                if (objD == xu) {
                    return xu;
                }
            }
            C1750Qv0.b(c1750Qv0);
            c1750Qv0.h(false);
            boolean z2 = c1750Qv0.m != null;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            InterfaceC2799aK2 interfaceC2799aK2 = this.f0.v;
            if (interfaceC2799aK2 == null && z2) {
                this.f0.l();
            }
            c5766lQ1 = new C5766lQ1();
            boolean z3 = interfaceC2799aK2 != null && z2;
            int i10 = this.f0.s;
            O12 o12 = (!z3 || (i10 != 0 && ((double) (i10 - this.f0.t)) / ((double) i10) < 0.8d)) ? O12.KEYWORD : O12.HYBRID;
            c5766lQ1.O = o12;
            c5766lQ2 = new C5766lQ1();
            c4696hQ1 = new C4696hQ1();
            if (o12 == O12.HYBRID) {
                jNanoTime2 = System.nanoTime();
                C1750Qv0 c1750Qv2 = this.f0;
                String tag = interfaceC2799aK2.getTag();
                String str13 = this.g0;
                synchronized (c1750Qv2.C) {
                    fArr = (float[]) c1750Qv2.C.get(new C9113xv0(tag, str13));
                }
                c5766lQ2.O = fArr;
                str2 = fArr != null ? "hit" : "miss";
                if (fArr == null && !this.h0) {
                    str2 = "skip";
                } else if (fArr == null) {
                    C1750Qv0 c1750Qv3 = this.f0;
                    String str14 = this.g0;
                    c1750Qv3.getClass();
                    C9113xv0 c9113xv0 = new C9113xv0(interfaceC2799aK2.getTag(), str14);
                    synchronized (c1750Qv3.D) {
                        VX vx6 = (VX) c1750Qv3.D.get(c9113xv0);
                        if (vx6 != null) {
                            vx = vx6;
                        } else {
                            WX wxC = AbstractC5030if3.c(c1750Qv3.e, c1750Qv3.f, new C9649zv0(interfaceC2799aK2, str14, c1750Qv3, null), 2);
                            c1750Qv3.D.put(c9113xv0, wxC);
                            wxC.U(new A1(c1750Qv3, c9113xv0, wxC, 27));
                            vx = wxC;
                        }
                    }
                    Long l = this.i0;
                    if (l == null) {
                        this.U = c5766lQ1;
                        this.V = c5766lQ2;
                        this.W = str2;
                        this.X = c4696hQ1;
                        this.Y = vx;
                        this.Z = c5766lQ2;
                        this.S = j;
                        this.T = jNanoTime2;
                        this.e0 = 2;
                        objW = vx.W(this);
                        xu = xu;
                        if (objW == xu) {
                            return xu;
                        }
                        c5766lQ4 = c5766lQ2;
                        j3 = jNanoTime2;
                        vx2 = vx;
                        fArr2 = (float[]) objW;
                        obj2 = vx2;
                        jNanoTime2 = j3;
                        c5766lQ2.O = fArr2;
                        if (c5766lQ4.O == null) {
                            c5181jE0 = (C5181jE0) obj2;
                            if (!c5181jE0.h0()) {
                                c4696hQ1.O = true;
                                str2 = "late";
                                c5181jE0.U(new B8(this.f0, Rg3.m(jNanoTime2), System.nanoTime()));
                            }
                        }
                        c5766lQ2 = c5766lQ4;
                    } else {
                        xu = xu;
                        long jLongValue = l.longValue();
                        C1127Kv0 c1127Kv0 = new C1127Kv0(vx, null);
                        this.U = c5766lQ1;
                        this.V = c5766lQ2;
                        this.W = str2;
                        this.X = c4696hQ1;
                        this.Y = vx;
                        this.Z = c5766lQ2;
                        this.S = j;
                        this.T = jNanoTime2;
                        this.e0 = 3;
                        objQ = AbstractC6885pb3.q(jLongValue, c1127Kv0, this);
                        if (objQ == xu) {
                            return xu;
                        }
                        c5766lQ4 = c5766lQ2;
                        j3 = jNanoTime2;
                        vx3 = vx;
                        fArr2 = (float[]) objQ;
                        obj2 = vx3;
                        jNanoTime2 = j3;
                        c5766lQ2.O = fArr2;
                        if (c5766lQ4.O == null) {
                            c5181jE0 = (C5181jE0) obj2;
                            if (!c5181jE0.h0()) {
                                c4696hQ1.O = true;
                                str2 = "late";
                                c5181jE0.U(new B8(this.f0, Rg3.m(jNanoTime2), System.nanoTime()));
                            }
                        }
                        c5766lQ2 = c5766lQ4;
                    }
                }
                long jM4 = Rg3.m(jNanoTime2);
                if (c5766lQ2.O == null) {
                    c5766lQ1.O = O12.KEYWORD;
                }
                this.f0.n();
                str = str2;
                c5766lQ3 = c5766lQ2;
                j2 = jM4;
                c4696hQ2 = c4696hQ1;
            } else {
                c5766lQ3 = c5766lQ2;
                c4696hQ2 = c4696hQ1;
                j2 = 0;
                str = "-";
            }
            c5766lQ5 = c5766lQ1;
            c5498kQ1 = new C5498kQ1();
            c5498kQ1.O = -1L;
            c1750Qv1 = this.f0;
            c0772Hk1 = c1750Qv1.j;
            str3 = this.g0;
            set = this.j0;
            i = this.k0;
            this.U = c5766lQ5;
            this.V = c5766lQ3;
            this.W = str;
            this.X = c4696hQ2;
            this.Y = c5498kQ1;
            this.Z = c0772Hk1;
            this.a0 = c1750Qv1;
            this.b0 = str3;
            c5766lQ6 = c5766lQ3;
            this.c0 = set;
            this.S = j;
            this.T = j2;
            this.d0 = i;
            this.e0 = 4;
            str4 = str;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            str5 = str4;
            c5766lQ7 = c5766lQ6;
            j4 = j;
            c5498kQ2 = c5498kQ1;
            i2 = i;
            interfaceC0460Ek2 = c0772Hk1;
            c4696hQ3 = c4696hQ2;
            interfaceC0460Ek3 = interfaceC0460Ek2;
            j5 = j2;
            long jNanoTime4 = System.nanoTime();
            mapD = c1750Qv1.l.d(QA2.h(str3));
            c5498kQ2.O = Rg3.m(jNanoTime4);
            double[] dArr4 = {Double.NaN, Double.NaN};
            C3869eK2 c3869eK3 = c1750Qv1.m;
            obj3 = c5766lQ7.O;
            if (obj3 != null) {
                j5 = j5;
                str6 = str5;
                map = null;
                arrayList = new ArrayList(c1750Qv1.k.size());
                it = c1750Qv1.k.values().iterator();
                while (it.hasNext()) {
                    c8845wv0 = (C8845wv0) it.next();
                    if (set != null) {
                    }
                    Set set3 = set;
                    j6 = c8845wv0.a;
                    Iterator it3 = it;
                    EnumC5024ie1 enumC5024ie2 = c8845wv0.b;
                    String str15 = str6;
                    long j10 = c8845wv0.c;
                    if (map != null) {
                        interfaceC0460Ek5 = interfaceC0460Ek3;
                        d2 = (Double) map.get(new Long(j6));
                        if (d2 == null) {
                            interfaceC0460Ek6 = interfaceC0460Ek5;
                        } else {
                            interfaceC0460Ek7 = interfaceC0460Ek5;
                        }
                        double dDoubleValue4 = d2.doubleValue();
                        d3 = (Double) mapD.get(new Long(c8845wv0.a));
                        if (d3 != null) {
                            dDoubleValue = d3.doubleValue();
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        arrayList.add(new C1854Rv0(j6, enumC5024ie2, j10, dDoubleValue4, dDoubleValue));
                        it = it3;
                        str6 = str15;
                        set = set3;
                        interfaceC0460Ek3 = interfaceC0460Ek7;
                        i2 = i2;
                        map = map;
                    } else {
                        interfaceC0460Ek6 = interfaceC0460Ek3;
                    }
                    d2 = new Double(Double.NaN);
                    interfaceC0460Ek7 = interfaceC0460Ek6;
                    double dDoubleValue5 = d2.doubleValue();
                    d3 = (Double) mapD.get(new Long(c8845wv0.a));
                    if (d3 != null) {
                        dDoubleValue = d3.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    arrayList.add(new C1854Rv0(j6, enumC5024ie2, j10, dDoubleValue5, dDoubleValue));
                    it = it3;
                    str6 = str15;
                    set = set3;
                    interfaceC0460Ek3 = interfaceC0460Ek7;
                    i2 = i2;
                    map = map;
                }
                String str16 = str6;
                interfaceC0460Ek5 = interfaceC0460Ek3;
                C2650Zm0 c2650Zm1 = new C2650Zm0(c1750Qv1, 5);
                HashSet hashSet2 = SG0.a;
                C5498kQ1 c5498kQ5 = c5498kQ2;
                q12D = Xe3.d(arrayList, (O12) c5766lQ5.O, dArr4[0], dArr4[1], i2, c1750Qv1.t, SG0.c(str3, c1750Qv1.l.n.size(), new C3663da(1, c1750Qv1.l, C2561Yq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 7), false, c2650Zm1), SG0.c(str3, c1750Qv1.l.n.size(), new C3663da(1, c1750Qv1.l, C2561Yq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 6), true, c2650Zm1));
                if (c4696hQ3.O) {
                    q12D = new Q12(q12D.a, q12D.b, q12D.c, q12D.d, q12D.e, q12D.f, true);
                }
                ((C0772Hk1) interfaceC0460Ek5).f(null);
                InterfaceC0139Bi0 interfaceC0139Bi1 = this.f0.d;
                long jM5 = Rg3.m(j4);
                long j11 = c5498kQ5.O;
                int i11 = this.f0.s;
                d = q12D.e;
                if (Double.isNaN(d)) {
                    str7 = "na";
                } else {
                    str7 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                }
                boolean z4 = q12D.a;
                String str17 = q12D.d.O;
                int size2 = q12D.b.size();
                int i12 = q12D.f;
                StringBuilder sbA2 = AbstractC2868ab2.a(jM5, "MEMSEARCH query ms=", " kw_ms=");
                sbA2.append(j11);
                PU1.h(sbA2, " emb_ms=", j5, " qcache=");
                NK.i(i11, str16, " n=", " top_z=", sbA2);
                sbA2.append(str7);
                sbA2.append(" found=");
                sbA2.append(z4);
                sbA2.append(" mode=");
                NK.i(size2, str17, " hits=", " pending=", sbA2);
                sbA2.append(i12);
                interfaceC0139Bi1.k(sbA2.toString());
                return q12D;
            }
            j5 = j5;
            str6 = str5;
            map = null;
            arrayList = new ArrayList(c1750Qv1.k.size());
            it = c1750Qv1.k.values().iterator();
            while (it.hasNext()) {
                c8845wv0 = (C8845wv0) it.next();
                if (set != null) {
                }
                Set set4 = set;
                j6 = c8845wv0.a;
                Iterator it4 = it;
                EnumC5024ie1 enumC5024ie3 = c8845wv0.b;
                String str18 = str6;
                long j12 = c8845wv0.c;
                if (map != null) {
                    interfaceC0460Ek5 = interfaceC0460Ek3;
                    d2 = (Double) map.get(new Long(j6));
                    if (d2 == null) {
                        interfaceC0460Ek6 = interfaceC0460Ek5;
                    } else {
                        interfaceC0460Ek7 = interfaceC0460Ek5;
                    }
                    double dDoubleValue6 = d2.doubleValue();
                    d3 = (Double) mapD.get(new Long(c8845wv0.a));
                    if (d3 != null) {
                        dDoubleValue = d3.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    arrayList.add(new C1854Rv0(j6, enumC5024ie3, j12, dDoubleValue6, dDoubleValue));
                    it = it4;
                    str6 = str18;
                    set = set4;
                    interfaceC0460Ek3 = interfaceC0460Ek7;
                    i2 = i2;
                    map = map;
                } else {
                    interfaceC0460Ek6 = interfaceC0460Ek3;
                }
                d2 = new Double(Double.NaN);
                interfaceC0460Ek7 = interfaceC0460Ek6;
                double dDoubleValue7 = d2.doubleValue();
                d3 = (Double) mapD.get(new Long(c8845wv0.a));
                if (d3 != null) {
                    dDoubleValue = d3.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                arrayList.add(new C1854Rv0(j6, enumC5024ie3, j12, dDoubleValue7, dDoubleValue));
                it = it4;
                str6 = str18;
                set = set4;
                interfaceC0460Ek3 = interfaceC0460Ek7;
                i2 = i2;
                map = map;
            }
            String str19 = str6;
            interfaceC0460Ek5 = interfaceC0460Ek3;
            C2650Zm0 c2650Zm2 = new C2650Zm0(c1750Qv1, 5);
            HashSet hashSet3 = SG0.a;
            C5498kQ1 c5498kQ6 = c5498kQ2;
            q12D = Xe3.d(arrayList, (O12) c5766lQ5.O, dArr4[0], dArr4[1], i2, c1750Qv1.t, SG0.c(str3, c1750Qv1.l.n.size(), new C3663da(1, c1750Qv1.l, C2561Yq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 7), false, c2650Zm2), SG0.c(str3, c1750Qv1.l.n.size(), new C3663da(1, c1750Qv1.l, C2561Yq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 6), true, c2650Zm2));
            if (c4696hQ3.O) {
                q12D = new Q12(q12D.a, q12D.b, q12D.c, q12D.d, q12D.e, q12D.f, true);
            }
            ((C0772Hk1) interfaceC0460Ek5).f(null);
            InterfaceC0139Bi0 interfaceC0139Bi2 = this.f0.d;
            long jM6 = Rg3.m(j4);
            long j13 = c5498kQ6.O;
            int i13 = this.f0.s;
            d = q12D.e;
            if (Double.isNaN(d)) {
                str7 = "na";
            } else {
                str7 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            }
            boolean z5 = q12D.a;
            String str110 = q12D.d.O;
            int size3 = q12D.b.size();
            int i14 = q12D.f;
            StringBuilder sbA3 = AbstractC2868ab2.a(jM6, "MEMSEARCH query ms=", " kw_ms=");
            sbA3.append(j13);
            PU1.h(sbA3, " emb_ms=", j5, " qcache=");
            NK.i(i13, str19, " n=", " top_z=", sbA3);
            sbA3.append(str7);
            sbA3.append(" found=");
            sbA3.append(z5);
            sbA3.append(" mode=");
            NK.i(size3, str110, " hits=", " pending=", sbA3);
            sbA3.append(i14);
            interfaceC0139Bi2.k(sbA3.toString());
            return q12D;
            ((C0772Hk1) interfaceC0460Ek4).f(null);
            throw th;
        } catch (Throwable th5) {
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th5;
        }
        j = jNanoTime;
    }
}
