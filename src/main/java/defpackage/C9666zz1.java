package defpackage;

import java.util.function.BiFunction;

/* JADX INFO: renamed from: zz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9666zz1 implements BiFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ C9666zz1(int i) {
        this.a = i;
        switch (i) {
            case 1:
                break;
            default:
                C2599Yz1 c2599Yz1 = C2599Yz1.W;
                break;
        }
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return (Integer) C2599Yz1.W.j(obj, obj2);
            default:
                return Integer.valueOf(((Integer) obj2).intValue() + ((Integer) obj).intValue());
        }
    }
}
