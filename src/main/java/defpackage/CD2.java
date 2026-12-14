package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CD2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FD2 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CD2(FD2 fd2, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = fd2;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                this.R.setValue(bool);
                AbstractC6494o8.p(this.Q.b, "voice_check", zBooleanValue);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                this.R.setValue(bool2);
                AbstractC6494o8.p(this.Q.b, "open_disarm", zBooleanValue2);
                break;
            case 2:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue3 = bool3.booleanValue();
                this.R.setValue(bool3);
                AbstractC6494o8.p(this.Q.b, "warn_first", zBooleanValue3);
                break;
            case 3:
                Boolean bool4 = (Boolean) obj;
                boolean zBooleanValue4 = bool4.booleanValue();
                this.R.setValue(bool4);
                AbstractC6494o8.p(this.Q.b, "relock", zBooleanValue4);
                break;
            case 4:
                Boolean bool5 = (Boolean) obj;
                boolean zBooleanValue5 = bool5.booleanValue();
                this.R.setValue(bool5);
                AbstractC6494o8.p(this.Q.b, "torch", zBooleanValue5);
                break;
            case 5:
                Boolean bool6 = (Boolean) obj;
                boolean zBooleanValue6 = bool6.booleanValue();
                this.R.setValue(bool6);
                AbstractC6494o8.p(this.Q.b, "alert_contacts", zBooleanValue6);
                break;
            case 6:
                Boolean bool7 = (Boolean) obj;
                boolean zBooleanValue7 = bool7.booleanValue();
                this.R.setValue(bool7);
                AbstractC6494o8.p(this.Q.b, "unplug", zBooleanValue7);
                break;
            default:
                Boolean bool8 = (Boolean) obj;
                boolean zBooleanValue8 = bool8.booleanValue();
                this.R.setValue(bool8);
                AbstractC6494o8.p(this.Q.b, "stealth", zBooleanValue8);
                break;
        }
        return UG2.a;
    }
}
