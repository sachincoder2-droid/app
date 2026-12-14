package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* JADX INFO: renamed from: uh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8253uh2 extends AbstractC4710hU {
    public SocialAlarmReceiver R;
    public Context S;
    public Object T;
    public Object U;
    public Object V;
    public String W;
    public /* synthetic */ Object X;
    public final /* synthetic */ SocialAlarmReceiver Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8253uh2(SocialAlarmReceiver socialAlarmReceiver, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return SocialAlarmReceiver.b(this.Y, null, null, null, this);
    }
}
