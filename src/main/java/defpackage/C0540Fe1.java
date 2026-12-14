package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Fe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0540Fe1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public JJ2 S;
    public List T;
    public List U;
    public ArrayList V;
    public C2203Ve1 W;
    public Iterator X;
    public long Y;
    public long Z;
    public boolean a0;
    public int b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ C2203Ve1 e0;
    public final /* synthetic */ byte[] f0;
    public final /* synthetic */ String g0;
    public final /* synthetic */ String h0;
    public final /* synthetic */ InterfaceC0659Gi0 i0;
    public final /* synthetic */ String j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0540Fe1(String str, C2203Ve1 c2203Ve1, byte[] bArr, String str2, String str3, InterfaceC0659Gi0 interfaceC0659Gi0, String str4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.d0 = str;
        this.e0 = c2203Ve1;
        this.f0 = bArr;
        this.g0 = str2;
        this.h0 = str3;
        this.i0 = interfaceC0659Gi0;
        this.j0 = str4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0540Fe1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0540Fe1 c0540Fe1 = new C0540Fe1(this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, interfaceC4174fU);
        c0540Fe1.c0 = obj;
        return c0540Fe1;
    }

    /* JADX WARN: Code duplicated, block: B:243:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:245:0x0614 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:246:0x0615  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v23, types: [Q50] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:246:0x0615 -> B:247:0x061e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 2388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0540Fe1.u(java.lang.Object):java.lang.Object");
    }
}
