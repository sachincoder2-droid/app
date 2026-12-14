package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8016tp extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC8883x32 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8016tp(InterfaceC8883x32 interfaceC8883x32, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC8883x32;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AtomicLong atomicLong = ((C9151y32) this.Q).d;
                long andIncrement = atomicLong.getAndIncrement();
                while (andIncrement == 0) {
                    andIncrement = atomicLong.getAndIncrement();
                }
                return Long.valueOf(andIncrement);
            default:
                AtomicLong atomicLong2 = ((C9151y32) this.Q).d;
                long andIncrement2 = atomicLong2.getAndIncrement();
                while (andIncrement2 == 0) {
                    andIncrement2 = atomicLong2.getAndIncrement();
                }
                return Long.valueOf(andIncrement2);
        }
    }
}
