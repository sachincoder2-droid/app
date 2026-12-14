package defpackage;

import android.os.Bundle;

/* JADX INFO: renamed from: Tl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2023Tl1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Bundle Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2023Tl1(int i, Bundle bundle) {
        super(1);
        this.P = i;
        this.Q = bundle;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(!this.Q.containsKey((String) obj));
            default:
                return Boolean.valueOf(!this.Q.containsKey((String) obj));
        }
    }
}
