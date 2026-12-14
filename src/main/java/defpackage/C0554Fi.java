package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: Fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0554Fi implements X42 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C0554Fi(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new C2974b0((Object[]) this.b, 1);
            case 1:
                return ((Iterable) this.b).iterator();
            case 2:
                return new KN0(this);
            default:
                return (Iterator) this.b;
        }
    }
}
