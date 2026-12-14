package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5382k0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Collection Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5382k0(int i, Collection collection) {
        super(1);
        this.P = i;
        this.Q = collection;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(this.Q.contains(obj));
            case 1:
                return Boolean.valueOf(this.Q.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.Q));
        }
    }
}
