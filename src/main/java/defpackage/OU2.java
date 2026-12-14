package defpackage;

import com.getmaya.android.data.wiki.WikiWorker;

/* JADX INFO: loaded from: classes.dex */
public final class OU2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ WikiWorker S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OU2(WikiWorker wikiWorker, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = wikiWorker;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.f(this);
    }
}
