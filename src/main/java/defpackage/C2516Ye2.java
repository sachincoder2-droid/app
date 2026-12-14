package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: Ye2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2516Ye2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C7739sm2 S;
    public Iterator T;
    public long U;
    public int V;
    public final /* synthetic */ C7739sm2 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ C8590vy1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC2232Vl2 a0;
    public final /* synthetic */ C8322uy1 b0;
    public final /* synthetic */ C8054ty1 c0;
    public final /* synthetic */ C2505Yc d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2516Ye2(C7739sm2 c7739sm2, long j, C8590vy1 c8590vy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, C8054ty1 c8054ty1, C2505Yc c2505Yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c7739sm2;
        this.X = j;
        this.Y = c8590vy1;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = c8322uy1;
        this.c0 = c8054ty1;
        this.d0 = c2505Yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2516Ye2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8322uy1 c8322uy1 = this.b0;
        return new C2516Ye2(this.W, this.X, this.Y, this.Z, (InterfaceC6123mk1) this.a0, c8322uy1, this.c0, this.d0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010a A[Catch: all -> 0x0196, TryCatch #0 {all -> 0x0196, blocks: (B:45:0x00f8, B:47:0x010a, B:50:0x0135, B:49:0x0119), top: B:88:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0119 A[Catch: all -> 0x0196, TryCatch #0 {all -> 0x0196, blocks: (B:45:0x00f8, B:47:0x010a, B:50:0x0135, B:49:0x0119), top: B:88:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x017b  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x017b -> B:93:0x017d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 657
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2516Ye2.u(java.lang.Object):java.lang.Object");
    }
}
