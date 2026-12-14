package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Yl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2544Yl2 extends AbstractC8865x0 implements InterfaceC6391nk1, InterfaceC9308ye0, InterfaceC1802Ri0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(C2544Yl2.class, Object.class, "_state$volatile");
    public int S;
    private volatile /* synthetic */ Object _state$volatile;

    public C2544Yl2(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.InterfaceC1802Ri0
    public final InterfaceC9308ye0 a(PU pu, int i, int i2) {
        return (((i < 0 || i >= 2) && i != -2) || i2 != 2) ? A63.f(this, pu, i, i2) : this;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e2 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007b, B:30:0x0083, B:33:0x008a, B:34:0x008e, B:36:0x0091, B:46:0x00b2, B:49:0x00bf, B:50:0x00d9, B:56:0x00eb, B:53:0x00e2, B:55:0x00e8, B:38:0x0097, B:42:0x009e, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00d9->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00be -> B:28:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.InterfaceC9308ye0
    public final java.lang.Object b(defpackage.InterfaceC9576ze0 r17, defpackage.InterfaceC4174fU r18) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2544Yl2.b(ze0, fU):java.lang.Object");
    }

    @Override // defpackage.AbstractC8865x0
    public final AbstractC9133y0 d() {
        return new C2648Zl2();
    }

    @Override // defpackage.AbstractC8865x0
    public final AbstractC9133y0[] e() {
        return new C2648Zl2[2];
    }

    @Override // defpackage.InterfaceC2336Wl2
    public final Object getValue() {
        C2659Zo1 c2659Zo1 = B53.a;
        Object obj = T.get(this);
        if (obj == c2659Zo1) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        C2659Zo1 c2659Zo1 = B53.a;
        if (obj == null) {
            obj = c2659Zo1;
        }
        if (obj2 == null) {
            obj2 = c2659Zo1;
        }
        return j(obj, obj2);
    }

    public final void i(Object obj) {
        if (obj == null) {
            obj = B53.a;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i;
        AbstractC9133y0[] abstractC9133y0Arr;
        C2659Zo1 c2659Zo1;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC2894ag3.b(obj3, obj)) {
                return false;
            }
            if (AbstractC2894ag3.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.S;
            if ((i2 & 1) != 0) {
                this.S = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.S = i3;
            AbstractC9133y0[] abstractC9133y0Arr2 = this.O;
            while (true) {
                C2648Zl2[] c2648Zl2Arr = (C2648Zl2[]) abstractC9133y0Arr2;
                if (c2648Zl2Arr != null) {
                    for (C2648Zl2 c2648Zl2 : c2648Zl2Arr) {
                        if (c2648Zl2 != null) {
                            AtomicReference atomicReference = c2648Zl2.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (c2659Zo1 = U63.b)) {
                                    break;
                                }
                                C2659Zo1 c2659Zo2 = U63.a;
                                if (obj4 != c2659Zo2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, c2659Zo2)) {
                                            ((C2181Uz) obj4).l(UG2.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, c2659Zo1)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.S;
                    if (i == i3) {
                        this.S = i3 + 1;
                        return true;
                    }
                    abstractC9133y0Arr = this.O;
                }
                abstractC9133y0Arr2 = abstractC9133y0Arr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.InterfaceC5587kk1
    public final void m() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.InterfaceC5587kk1
    public final boolean n(Object obj) {
        j(null, obj);
        return true;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        i(obj);
        return UG2.a;
    }
}
