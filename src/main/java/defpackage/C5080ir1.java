package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ir1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5080ir1 implements InterfaceC6031mP2 {
    public final Context a;
    public final Object b;

    public C5080ir1(Context context, Object obj) {
        this.a = context;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final void a() {
    }

    @Override // defpackage.InterfaceC6031mP2
    public final C7095qN2 b(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        InterfaceC4009er1 interfaceC4009er1 = (InterfaceC4009er1) AbstractC5030if3.g(O50.O, new C4813hr1(this, str, interfaceC0139Bi1, null));
        if (interfaceC4009er1 instanceof C3474cr1) {
            return null;
        }
        if (interfaceC4009er1 instanceof C3207br1) {
            return ((C3207br1) interfaceC4009er1).a.a();
        }
        if (AbstractC2894ag3.b(interfaceC4009er1, C2939ar1.a)) {
            return new C7095qN2(3, "still loading");
        }
        if (AbstractC2894ag3.b(interfaceC4009er1, C3741dr1.a)) {
            return new C7095qN2(4, "nothing sayable");
        }
        throw new C6288nN();
    }

    @Override // defpackage.InterfaceC6031mP2
    public final int c() {
        return 0;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final String getName() {
        return "hunter_local";
    }
}
