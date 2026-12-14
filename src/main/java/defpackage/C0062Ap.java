package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: renamed from: Ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0062Ap extends AbstractC4434gS {
    public final C1945Ss f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0062Ap(Context context, C6595oW2 c6595oW2, int i) {
        super(context, c6595oW2);
        this.g = i;
        this.f = new C1945Ss(this, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // defpackage.AbstractC4434gS
    public final Object a() {
        boolean z = false;
        Context context = this.b;
        switch (this.g) {
            case 0:
                Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver != null) {
                    int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                    return Boolean.valueOf(intExtra == 2 || intExtra == 5);
                }
                Ki3 ki3W = Ki3.w();
                int i = AbstractC0166Bp.a;
                ki3W.getClass();
                return Boolean.FALSE;
            case 1:
                Intent intentRegisterReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver2 != null) {
                    return Boolean.valueOf(intentRegisterReceiver2.getIntExtra("status", -1) == 1 || ((float) intentRegisterReceiver2.getIntExtra("level", -1)) / ((float) intentRegisterReceiver2.getIntExtra("scale", -1)) > 0.15f);
                }
                Ki3 ki3W2 = Ki3.w();
                int i2 = AbstractC0270Cp.a;
                ki3W2.getClass();
                return Boolean.FALSE;
            default:
                Intent intentRegisterReceiver3 = context.registerReceiver(null, e());
                if (intentRegisterReceiver3 == null || intentRegisterReceiver3.getAction() == null) {
                    z = true;
                } else {
                    String action = intentRegisterReceiver3.getAction();
                    if (action != null) {
                        int iHashCode = action.hashCode();
                        if (iHashCode == -1181163412) {
                            action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                        } else if (iHashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // defpackage.AbstractC4434gS
    public final void c() {
        Ki3 ki3W = Ki3.w();
        int i = AbstractC2049Ts.a;
        ki3W.getClass();
        this.b.registerReceiver(this.f, e());
    }

    @Override // defpackage.AbstractC4434gS
    public final void d() {
        Ki3 ki3W = Ki3.w();
        int i = AbstractC2049Ts.a;
        ki3W.getClass();
        this.b.unregisterReceiver(this.f);
    }

    public final IntentFilter e() {
        switch (this.g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f(Intent intent) {
        switch (this.g) {
            case 0:
                String action = intent.getAction();
                if (action != null) {
                    Ki3 ki3W = Ki3.w();
                    int i = AbstractC0166Bp.a;
                    ki3W.getClass();
                    switch (action.hashCode()) {
                        case -1886648615:
                            if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                b(Boolean.FALSE);
                                break;
                            }
                            break;
                        case -54942926:
                            if (action.equals("android.os.action.DISCHARGING")) {
                                b(Boolean.FALSE);
                                break;
                            }
                            break;
                        case 948344062:
                            if (action.equals("android.os.action.CHARGING")) {
                                b(Boolean.TRUE);
                                break;
                            }
                            break;
                        case 1019184907:
                            if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                b(Boolean.TRUE);
                                break;
                            }
                            break;
                    }
                }
                break;
            case 1:
                if (intent.getAction() != null) {
                    Ki3 ki3W2 = Ki3.w();
                    int i2 = AbstractC0270Cp.a;
                    intent.getAction();
                    ki3W2.getClass();
                    String action2 = intent.getAction();
                    if (action2 != null) {
                        int iHashCode = action2.hashCode();
                        if (iHashCode != -1980154005) {
                            if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                b(Boolean.FALSE);
                            }
                            break;
                        } else if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                            b(Boolean.TRUE);
                            break;
                        }
                    }
                }
                break;
            default:
                if (intent.getAction() != null) {
                    Ki3 ki3W3 = Ki3.w();
                    int i3 = AbstractC0573Fm2.a;
                    intent.getAction();
                    ki3W3.getClass();
                    String action3 = intent.getAction();
                    if (action3 != null) {
                        int iHashCode2 = action3.hashCode();
                        if (iHashCode2 != -1181163412) {
                            if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                b(Boolean.TRUE);
                            }
                            break;
                        } else if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                            b(Boolean.FALSE);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
