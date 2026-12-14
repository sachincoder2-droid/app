package defpackage;

/* JADX INFO: renamed from: dJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3596dJ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4696hQ1 S;
    public C5766lQ1 T;
    public C5230jQ1 U;
    public float V;
    public float W;
    public float X;
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ GY c0;
    public final /* synthetic */ C6666om0 d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3596dJ0(int i, GY gy, C6666om0 c6666om0, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.b0 = i;
        this.c0 = gy;
        this.d0 = c6666om0;
        this.e0 = i2;
    }

    public static final boolean x(boolean z, C6666om0 c6666om0, int i, int i2) {
        if (z) {
            if (c6666om0.E() <= i && (c6666om0.E() != i || ((C9224yK0) c6666om0.P).d.b() <= i2)) {
                return false;
            }
        } else if (c6666om0.E() >= i && (c6666om0.E() != i || ((C9224yK0) c6666om0.P).d.b() >= i2)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3596dJ0) r((InterfaceC4174fU) obj2, (T02) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3596dJ0 c3596dJ0 = new C3596dJ0(this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
        c3596dJ0.a0 = obj;
        return c3596dJ0;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00cc A[Catch: LD0 -> 0x01e7, TRY_LEAVE, TryCatch #10 {LD0 -> 0x01e7, blocks: (B:27:0x00c0, B:29:0x00cc), top: B:143:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0185  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0185 -> B:137:0x018c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3596dJ0.u(java.lang.Object):java.lang.Object");
    }
}
