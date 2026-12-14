package defpackage;

import java.util.function.IntUnaryOperator;

/* JADX INFO: renamed from: hk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4784hk0 implements IntUnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C4784hk0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        switch (this.a) {
            case 0:
                int size = i - ((C3570dC2) this.b).a.size();
                if (size < 0) {
                    return 0;
                }
                return size;
            default:
                int length = i - ((byte[]) this.b).length;
                if (length < 0) {
                    return 0;
                }
                return length;
        }
    }
}
