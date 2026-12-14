package defpackage;

import com.getmaya.android.notify.NoticeWorker;

/* JADX INFO: renamed from: zo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9622zo1 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ NoticeWorker S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9622zo1(NoticeWorker noticeWorker, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = noticeWorker;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.f(this);
    }
}
