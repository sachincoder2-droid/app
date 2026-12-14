package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UX0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 4;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UX0(InterfaceC6123mk1 interfaceC6123mk1, WU wu, InterfaceC6123mk1 interfaceC6123mk2, C5730lH1 c5730lH1, String str, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(1);
        this.R = interfaceC6123mk1;
        this.T = wu;
        this.S = interfaceC6123mk2;
        this.U = c5730lH1;
        this.W = str;
        this.V = interfaceC6123mk3;
        this.Q = interfaceC6123mk4;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[LOOP:1: B:38:0x00d8->B:113:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v15 java.lang.Object, still in use, count: 2, list:
          (r8v15 java.lang.Object) from 0x00c1: PHI (r8 I:??) = (r8v5 java.lang.Object), (r8v15 java.lang.Object) binds: [B:27:0x00c0, B:109:0x00c1] A[DONT_GENERATE, DONT_INLINE]
          (r8v15 java.lang.Object) from 0x00b7: CHECK_CAST (Y82) (r8v15 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.InterfaceC0139Bi0
    public final java.lang.Object k(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.UX0.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UX0(CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(1);
        this.S = cg2;
        this.R = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.Q = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UX0(Context context, C1033Jx2 c1033Jx2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(1);
        this.Q = context;
        this.S = c1033Jx2;
        this.T = interfaceC0035Ai0;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UX0(Context context, List list, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy1) {
        super(1);
        this.Q = context;
        this.S = list;
        this.R = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.V = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UX0(List list, C3639dU c3639dU, C5730lH1 c5730lH1, C8322uy1 c8322uy1, Context context, String str, InterfaceC6123mk1 interfaceC6123mk1) {
        super(1);
        this.S = list;
        this.T = c3639dU;
        this.U = c5730lH1;
        this.V = c8322uy1;
        this.Q = context;
        this.W = str;
        this.R = interfaceC6123mk1;
    }
}
