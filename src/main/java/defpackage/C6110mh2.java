package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* JADX INFO: renamed from: mh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6110mh2 extends AbstractC4710hU {
    public Context R;
    public /* synthetic */ Object S;
    public final /* synthetic */ SocialAlarmReceiver T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6110mh2(SocialAlarmReceiver socialAlarmReceiver, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        C3639dU c3639dU = SocialAlarmReceiver.a;
        return this.T.d(null, this);
    }
}
