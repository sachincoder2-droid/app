package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: np1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6411np1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public EH0 S;
    public C5625ku T;
    public String U;
    public C5911ly1 V;
    public String W;
    public Iterator X;
    public int Y;
    public final /* synthetic */ Map Z;
    public final /* synthetic */ EH0 a0;
    public final /* synthetic */ C5625ku b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ C5911ly1 d0;
    public final /* synthetic */ String e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6411np1(Map map, EH0 eh0, C5625ku c5625ku, String str, C5911ly1 c5911ly1, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = map;
        this.a0 = eh0;
        this.b0 = c5625ku;
        this.c0 = str;
        this.d0 = c5911ly1;
        this.e0 = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6411np1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6411np1(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    /* JADX WARN: Code duplicated, block: B:13:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x00bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00bb -> B:15:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            XU r1 = defpackage.XU.O
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2b
            if (r2 != r3) goto L23
            java.util.Iterator r2 = r0.X
            java.lang.String r4 = r0.W
            ly1 r5 = r0.V
            java.lang.String r6 = r0.U
            ku r7 = r0.T
            EH0 r8 = r0.S
            defpackage.Gg3.i(r24)
            r9 = r1
            r13 = r4
            r15 = r5
            r14 = r6
            r11 = r7
            r12 = r8
            r5 = r3
            goto Lc1
        L23:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2b:
            defpackage.Gg3.i(r24)
            java.util.Map r2 = r0.Z
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
            EH0 r4 = r0.a0
            ku r5 = r0.b0
            java.lang.String r6 = r0.c0
            ly1 r7 = r0.d0
            java.lang.String r8 = r0.e0
            r12 = r4
            r11 = r5
            r14 = r6
            r15 = r7
            r13 = r8
        L47:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto Lc4
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            r7 = r5
            vH0 r7 = (defpackage.EnumC8408vH0) r7
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            double r8 = r4.doubleValue()
            pH0 r10 = new pH0
            long r5 = r11.a
            java.lang.Object r4 = r15.O
            java.lang.Number r4 = (java.lang.Number) r4
            long r16 = r4.longValue()
            java.lang.Object r4 = r15.P
            java.lang.Number r4 = (java.lang.Number) r4
            long r18 = r4.longValue()
            r4 = r10
            r20 = r10
            r10 = r14
            r21 = r1
            r1 = r11
            r3 = r12
            r11 = r16
            r24 = r2
            r16 = r13
            r2 = r14
            r13 = r18
            r22 = r15
            r15 = r16
            r4.<init>(r5, r7, r8, r10, r11, r13, r15)
            r0.S = r3
            r0.T = r1
            r0.U = r2
            r7 = r22
            r0.V = r7
            r8 = r16
            r0.W = r8
            r4 = r24
            r0.X = r4
            r5 = 1
            r0.Y = r5
            r3.getClass()
            uX r6 = defpackage.AbstractC5651l00.b
            xH0 r9 = new xH0
            r10 = 0
            r11 = r20
            r9.<init>(r3, r11, r10)
            java.lang.Object r6 = defpackage.AbstractC5030if3.h(r6, r9, r0)
            r9 = r21
            if (r6 != r9) goto Lbb
            return r9
        Lbb:
            r11 = r1
            r14 = r2
            r12 = r3
            r2 = r4
            r15 = r7
            r13 = r8
        Lc1:
            r3 = r5
            r1 = r9
            goto L47
        Lc4:
            UG2 r1 = defpackage.UG2.a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6411np1.u(java.lang.Object):java.lang.Object");
    }
}
