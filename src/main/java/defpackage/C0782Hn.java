package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0782Hn {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C0782Hn.class, "notCompletedCount$volatile");
    public final VX[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C0782Hn(VX[] vxArr) {
        this.a = vxArr;
        this.notCompletedCount$volatile = vxArr.length;
    }
}
