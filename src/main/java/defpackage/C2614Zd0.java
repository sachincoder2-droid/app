package defpackage;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: renamed from: Zd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2614Zd0 implements InterfaceC3215bt1 {
    public final /* synthetic */ int O;
    public final /* synthetic */ FirebaseMessaging P;

    public /* synthetic */ C2614Zd0(FirebaseMessaging firebaseMessaging, int i) {
        this.O = i;
        this.P = firebaseMessaging;
    }

    @Override // defpackage.InterfaceC3215bt1
    public final void e(Object obj) {
        boolean z;
        switch (this.O) {
            case 0:
                XC2 xc2 = (XC2) obj;
                if (!this.P.e.h() || xc2.h.a() == null) {
                    return;
                }
                synchronized (xc2) {
                    z = xc2.g;
                }
                if (z) {
                    return;
                }
                xc2.f(0L);
                return;
            default:
                C8679wI c8679wI = (C8679wI) obj;
                C8097u70 c8097u70 = FirebaseMessaging.k;
                FirebaseMessaging firebaseMessaging = this.P;
                firebaseMessaging.getClass();
                if (c8679wI != null) {
                    AbstractC4341g53.b(c8679wI.O);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
