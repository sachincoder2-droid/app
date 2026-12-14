package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.Locale;

/* JADX INFO: renamed from: m91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5965m91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ C5286jd2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5965m91(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, String str, String str2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = c5286jd2;
        this.V = str;
        this.W = str2;
        this.X = context;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5965m91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5965m91(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC9373yt0 interfaceC9373yt0;
        String strG;
        int i;
        XU xu = XU.O;
        int i2 = this.S;
        C8033tt0 c8033tt0 = C8033tt0.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C0853Ie2 c0853Ie2 = this.T;
                String str = this.U.a;
                String str2 = this.V;
                String str3 = this.W;
                this.S = 1;
                c0853Ie2.getClass();
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1992Td2(c0853Ie2, str, str2, str3, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            interfaceC9373yt0 = (InterfaceC9373yt0) obj;
            AbstractC6190n03.g(interfaceC6123mk1, false);
        } catch (Exception unused) {
            AbstractC6190n03.g(interfaceC6123mk1, false);
            interfaceC9373yt0 = c8033tt0;
        } catch (Throwable th) {
            AbstractC6190n03.g(interfaceC6123mk1, false);
            throw th;
        }
        boolean z = interfaceC9373yt0 instanceof C8569vt0;
        String str4 = null;
        if (z) {
            this.Z.setValue(null);
            Context context = this.X;
            AbstractC6190n03.h(context, AbstractC8765wc3.h(context, R.string.toolsui_home_pw_changed, new Object[0]));
        } else {
            if (!z) {
                if (interfaceC9373yt0.equals(C9105xt0.a)) {
                    str4 = "The current password is not right. If it was forgotten, hold the button on the box for 5 seconds — the password goes back to \"admin\".";
                } else {
                    if (interfaceC9373yt0 instanceof C8837wt0) {
                        String lowerCase = AbstractC5868ln2.s0(((C8837wt0) interfaceC9373yt0).a).toString().toLowerCase(Locale.ROOT);
                        int iHashCode = lowerCase.hashCode();
                        if (iHashCode != 3327612) {
                            if (iHashCode != 109413500) {
                                if (iHashCode == 1544803905 && lowerCase.equals("default")) {
                                    i = 4;
                                } else {
                                    i = 3;
                                }
                            } else if (lowerCase.equals("short")) {
                                i = 1;
                            } else {
                                i = 3;
                            }
                        } else if (lowerCase.equals("long")) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                        int iC = AbstractC0094Ax.C(i);
                        if (iC == 0) {
                            strG = "Use at least 4 characters.";
                        } else if (iC == 1) {
                            strG = "Use at most 32 characters.";
                        } else if (iC == 2) {
                            strG = "Use English letters, numbers and symbols only, with no space at the start or end.";
                        } else {
                            if (iC != 3) {
                                throw new C6288nN();
                            }
                            strG = "\"admin\" is the default — choose a password of your own.";
                        }
                    } else if (interfaceC9373yt0 instanceof C7765st0) {
                        int i3 = ((C7765st0) interfaceC9373yt0).a;
                        strG = i3 > 0 ? AbstractC1329Mu.g("Too many wrong passwords — the box takes none for ", i3, " seconds. Wait, then try again.") : "Too many wrong passwords — the box is locked for a minute. Wait, then try again.";
                    } else if (interfaceC9373yt0.equals(C7497rt0.a)) {
                        str4 = "Someone else changed this box's password first. Enter the new one, then change it.";
                    } else if (interfaceC9373yt0.equals(C8301ut0.a)) {
                        str4 = "The box can't be reached — be on its WiFi, or wait until it is online.";
                    } else {
                        if (!interfaceC9373yt0.equals(c8033tt0)) {
                            throw new C6288nN();
                        }
                        str4 = "The box didn't answer. If the password did change, this phone will ask for the new one.";
                    }
                    str4 = strG;
                }
            }
            this.a0.setValue(str4);
        }
        return UG2.a;
    }
}
