package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: tX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7938tX2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C2628Zg2 P;
    public final /* synthetic */ C2628Zg2 Q;
    public final /* synthetic */ C2628Zg2 R;
    public final /* synthetic */ C2628Zg2 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ SimpleDateFormat V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC0035Ai0 h0;
    public final /* synthetic */ InterfaceC6123mk1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7938tX2(C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, C2628Zg2 c2628Zg4, C2628Zg2 c2628Zg5, InterfaceC6123mk1 interfaceC6123mk1, long j, SimpleDateFormat simpleDateFormat, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk11) {
        super(1);
        this.P = c2628Zg2;
        this.Q = c2628Zg3;
        this.R = c2628Zg4;
        this.S = c2628Zg5;
        this.T = interfaceC6123mk1;
        this.U = j;
        this.V = simpleDateFormat;
        this.W = interfaceC6123mk2;
        this.X = c3639dU;
        this.Y = context;
        this.Z = interfaceC6123mk3;
        this.a0 = interfaceC6123mk4;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
        this.d0 = interfaceC6123mk7;
        this.e0 = interfaceC6123mk8;
        this.f0 = interfaceC6123mk9;
        this.g0 = interfaceC6123mk10;
        this.h0 = interfaceC0035Ai0;
        this.i0 = interfaceC6123mk11;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x01fe  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C6009mK0 c6009mK0 = (C6009mK0) obj;
        C6009mK0.i(c6009mK0, null, UP.a, 3);
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        boolean zIsEmpty = ((BL1) interfaceC6123mk1.getValue()).a.isEmpty();
        WU wu = this.X;
        if (zIsEmpty) {
            C6009mK0.i(c6009mK0, null, UP.b, 3);
        } else {
            List list = GL1.a;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CL1 cl1 = (CL1) ((BL1) interfaceC6123mk1.getValue()).a.get((String) ((C5911ly1) it.next()).O);
                if (cl1 != null) {
                    arrayList.add(cl1);
                }
            }
            c6009mK0.j(arrayList.size(), new NK2(8, arrayList), new NK2(9, arrayList), new JN(new C7402rX2(arrayList, this.U, this.V, this.W, (C3639dU) wu, this.Y, this.T), true, -632812321));
        }
        C2628Zg2 c2628Zg2 = this.P;
        if (!c2628Zg2.isEmpty()) {
            C6009mK0.i(c6009mK0, null, UP.c, 3);
            c6009mK0.j(c2628Zg2.size(), new NK2(10, c2628Zg2), new NK2(11, c2628Zg2), new JN(new C7670sX2(c2628Zg2, this.U, this.V, this.Z), true, -632812321));
        }
        String str = null;
        int i = 3;
        C6009mK0.i(c6009mK0, null, UP.d, 3);
        C2628Zg2 c2628Zg3 = this.Q;
        boolean z = !c2628Zg3.isEmpty();
        C2628Zg2 c2628Zg4 = this.R;
        if (z) {
            C6009mK0.i(c6009mK0, null, UP.e, 3);
            c6009mK0.j(c2628Zg3.size(), new NK2(2, c2628Zg3), new NK2(3, c2628Zg3), new JN(new YZ0(c2628Zg3, this.U, this.Y, (C3639dU) wu, c2628Zg3), true, -632812321));
            if (!c2628Zg4.isEmpty()) {
                str = null;
                i = 3;
                C6009mK0.i(c6009mK0, null, UP.f, 3);
            } else {
                str = null;
                i = 3;
            }
        }
        if (!c2628Zg4.isEmpty()) {
            C6009mK0.i(c6009mK0, str, UP.g, i);
            c6009mK0.j(c2628Zg4.size(), new NK2(4, c2628Zg4), new NK2(5, c2628Zg4), new JN(new YZ0(c2628Zg4, this.U, this.V, this.a0, this.b0), true, -632812321));
            if (Qg3.f(this.c0) > c2628Zg4.size()) {
                int i2 = 4;
                C6009mK0.i(c6009mK0, null, new JN(new C2411Xe1(i2, this.U, this.R, this.c0, this.d0), true, -1538897371), 3);
            }
        }
        C2628Zg2 c2628Zg5 = this.S;
        boolean z2 = !c2628Zg5.isEmpty();
        long j = this.U;
        if (z2) {
            InterfaceC6123mk1 interfaceC6123mk2 = this.e0;
            C6009mK0.i(c6009mK0, null, new JN(new C9228yL0(c2628Zg5, j, interfaceC6123mk2, 2), true, 1329664459), 3);
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                c6009mK0.j(c2628Zg5.size(), new NK2(6, c2628Zg5), new NK2(7, c2628Zg5), new JN(new C7402rX2(c2628Zg5, this.U, this.V, (C3639dU) wu, c2628Zg5, this.Y, this.f0), true, -632812321));
            }
        }
        C6009mK0.i(c6009mK0, null, new JN(new C2411Xe1(this.U, this.g0, (C3639dU) wu, this.Y), true, -743751314), 3);
        C6009mK0.i(c6009mK0, null, UP.h, 3);
        C6009mK0.i(c6009mK0, null, new JN(new K91(j, this.h0, 2), true, 1781744368), 3);
        if (!c2628Zg4.isEmpty()) {
            C6009mK0.i(c6009mK0, null, new JN(new C3698dh(this.i0, 26), true, 444928652), 3);
        }
        return UG2.a;
    }
}
