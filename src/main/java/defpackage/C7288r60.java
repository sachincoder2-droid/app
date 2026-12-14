package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: r60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7288r60 implements InterfaceC3005b60, InterfaceC0168Bp1 {
    public final LinkedHashMap O = new LinkedHashMap();
    public EnumC1118Kt P = EnumC1118Kt.P;
    public final ArrayList Q = new ArrayList();
    public final /* synthetic */ C8360v60 R;

    public C7288r60(C8360v60 c8360v60) {
        this.R = c8360v60;
    }

    @Override // defpackage.InterfaceC0168Bp1
    public final InterfaceFutureC7364rO0 a() {
        return Kf3.i(new C6217n60(this, 0));
    }

    @Override // defpackage.InterfaceC0168Bp1
    public final void b(Executor executor, InterfaceC0064Ap1 interfaceC0064Ap1) {
        this.R.h.execute(new RunnableC3524d3(this, interfaceC0064Ap1, executor, 11));
    }

    public final void c(boolean z) {
        EnumC1118Kt enumC1118Kt = EnumC1118Kt.P;
        EnumC1118Kt enumC1118Kt2 = z ? EnumC1118Kt.O : enumC1118Kt;
        if (this.P == enumC1118Kt2) {
            return;
        }
        this.P = enumC1118Kt2;
        if (enumC1118Kt2 == enumC1118Kt) {
            ArrayList arrayList = this.Q;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC7364rO0) it.next()).cancel(true);
            }
            arrayList.clear();
        }
        for (Map.Entry entry : this.O.entrySet()) {
            try {
                ((Executor) entry.getValue()).execute(new RunnableC6485o60(0, entry, enumC1118Kt2));
            } catch (RejectedExecutionException unused) {
                String str = this.R.a;
            }
        }
    }

    @Override // defpackage.InterfaceC0168Bp1
    public final void g(InterfaceC0064Ap1 interfaceC0064Ap1) {
        this.R.h.execute(new RunnableC6485o60(2, this, interfaceC0064Ap1));
    }
}
