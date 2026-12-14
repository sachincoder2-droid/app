package defpackage;

import com.getmaya.android.ui.facelock.FaceLockActivity;

/* JADX INFO: renamed from: ka0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5537ka0 extends AbstractC7754sq1 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5537ka0(Object obj, int i) {
        super(false);
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.AbstractC7754sq1
    public final void a() {
        switch (this.d) {
            case 0:
                FaceLockActivity.l((FaceLockActivity) this.e);
                return;
            case 1:
                ((C7398rW2) this.e).r();
                throw null;
            case 2:
                ((C3454cm1) this.e).k();
                return;
            default:
                ((InterfaceC0139Bi0) this.e).k(this);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5537ka0(FaceLockActivity faceLockActivity) {
        super(true);
        this.d = 0;
        this.e = faceLockActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5537ka0(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        super(z);
        this.d = 3;
        this.e = interfaceC0139Bi0;
    }
}
