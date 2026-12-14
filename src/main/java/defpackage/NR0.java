package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class NR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public final /* synthetic */ long U;
    public final /* synthetic */ C8720wS0 V;
    public final /* synthetic */ C2505Yc W;
    public final /* synthetic */ C8590vy1 X;
    public final /* synthetic */ C8322uy1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NR0(long j, C8720wS0 c8720wS0, C2505Yc c2505Yc, C8590vy1 c8590vy1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = j;
        this.V = c8720wS0;
        this.W = c2505Yc;
        this.X = c8590vy1;
        this.Y = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((NR0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new NR0(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[LOOP:0: B:29:0x0080->B:31:0x0084, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [Q50] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int iA;
        boolean z;
        ?? arrayList;
        MR0 mr0;
        int i;
        int i2;
        int i3;
        int i4;
        EnumC8377v92 enumC8377v92;
        XU xu = XU.O;
        int i5 = this.T;
        UG2 ug2 = UG2.a;
        C2505Yc c2505Yc = this.W;
        C8720wS0 c8720wS0 = this.V;
        if (i5 == 0) {
            Gg3.i(obj);
            C3208br2 c3208br2 = XR0.a;
            C8590vy1 c8590vy1 = this.X;
            long jH = c8590vy1.h();
            long j = this.U;
            if (j == jH || c8720wS0 == null) {
                c8590vy1.i(j);
                Float f = new Float(Float.MAX_VALUE);
                this.T = 1;
                return c2505Yc.e(this, f) == xu ? xu : ug2;
            }
            c8590vy1.i(j);
            C7916tS0 c7916tS0 = C7916tS0.a;
            iA = (int) C7916tS0.a(c8720wS0);
            this.Y.i(iA);
            Float f2 = new Float(0.0f);
            this.S = iA;
            this.T = 2;
            if (c2505Yc.e(this, f2) == xu) {
                return xu;
            }
            z = c8720wS0.b.c;
            arrayList = Q50.O;
            if (!z) {
                i = c8720wS0.d;
                i2 = c8720wS0.c;
                if (i2 == -1) {
                    i3 = 1;
                } else {
                    i3 = i - i2;
                }
                if (i3 > 0) {
                    arrayList = new ArrayList(i3);
                    i4 = 1;
                    while (i4 < i3) {
                        arrayList.add(new DV(((long) i4) * 150, EnumC8377v92.W));
                        i4++;
                        i3 = i3;
                    }
                    int i6 = i3;
                    if (true ^ c8720wS0.e.isEmpty()) {
                        enumC8377v92 = EnumC8377v92.X;
                    } else if (i == 56) {
                        enumC8377v92 = EnumC8377v92.Y;
                    } else {
                        enumC8377v92 = EnumC8377v92.W;
                    }
                    arrayList.add(new DV(((long) i6) * 150, enumC8377v92));
                }
            }
            mr0 = new MR0(c2505Yc, iA, arrayList, null);
            this.T = 3;
            if (AbstractC8746wY2.h(mr0, this) == xu) {
                return xu;
            }
        } else {
            if (i5 == 1) {
                Gg3.i(obj);
            }
            if (i5 == 2) {
                iA = this.S;
                Gg3.i(obj);
                z = c8720wS0.b.c;
                arrayList = Q50.O;
                if (!z) {
                    i = c8720wS0.d;
                    i2 = c8720wS0.c;
                    if (i2 == -1) {
                        i3 = 1;
                    } else {
                        i3 = i - i2;
                    }
                    if (i3 > 0) {
                        arrayList = new ArrayList(i3);
                        i4 = 1;
                        while (i4 < i3) {
                            arrayList.add(new DV(((long) i4) * 150, EnumC8377v92.W));
                            i4++;
                            i3 = i3;
                        }
                        int i7 = i3;
                        if (true ^ c8720wS0.e.isEmpty()) {
                            enumC8377v92 = EnumC8377v92.X;
                        } else if (i == 56) {
                            enumC8377v92 = EnumC8377v92.Y;
                        } else {
                            enumC8377v92 = EnumC8377v92.W;
                        }
                        arrayList.add(new DV(((long) i7) * 150, enumC8377v92));
                    }
                }
                mr0 = new MR0(c2505Yc, iA, arrayList, null);
                this.T = 3;
                if (AbstractC8746wY2.h(mr0, this) == xu) {
                    return xu;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        }
        return ug2;
    }
}
