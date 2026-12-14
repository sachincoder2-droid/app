package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: Ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1945Ss extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1945Ss(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                ((C0062Ap) this.b).f(intent);
                break;
            case 1:
                try {
                    C9283yZ.a((C9283yZ) this.b, intent);
                } catch (Exception unused) {
                    intent.getAction();
                    return;
                }
                break;
            case 2:
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            C0939Ja0.a.d();
                            break;
                        }
                    } else if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        MayaForegroundService mayaForegroundService = (MayaForegroundService) this.b;
                        GD0 gd0 = MayaForegroundService.T5;
                        mayaForegroundService.getClass();
                        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new L61(mayaForegroundService, "owed", 2, null), 3);
                        C0835Ia0 c0835Ia0M = C0835Ia0.b.m(mayaForegroundService.getApplicationContext());
                        Calendar calendar = Calendar.getInstance();
                        int i = calendar.get(11);
                        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.getTime());
                        boolean z = c0835Ia0M.a.getBoolean("hello_on", false);
                        int i2 = c0835Ia0M.a.getInt("hello_from", 5);
                        int i3 = c0835Ia0M.a.getInt("hello_to", 12);
                        String string = c0835Ia0M.a.getString("hello_day", "");
                        String str2 = string != null ? string : "";
                        if (z && !str2.equals(str) && i2 != i3) {
                            if (i2 < i3) {
                                if (i2 > i || i >= i3) {
                                }
                            } else if (i < i2 && i >= i3) {
                            }
                            if (mayaForegroundService.P == null) {
                                SD0 sd0 = mayaForegroundService.i2;
                                if ((sd0 == null || !sd0.c()) && !mayaForegroundService.n2()) {
                                    C2020Tk2 c2020Tk2 = mayaForegroundService.a5;
                                    if (c2020Tk2 == null || !c2020Tk2.c()) {
                                        C7324rE0 c7324rE0 = MainActivity.n0;
                                        if (!MainActivity.o0) {
                                            String str3 = AbstractC0546Fg.a;
                                            if (AbstractC0546Fg.d == null) {
                                                mayaForegroundService.a5 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new A51(mayaForegroundService, c0835Ia0M, str, i, null), 3);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            default:
                String action2 = intent.getAction();
                if (action2 != null) {
                    int iHashCode2 = action2.hashCode();
                    C6787pD2 c6787pD2 = (C6787pD2) this.b;
                    if (iHashCode2 == -1886648615) {
                        if (action2.equals("android.intent.action.ACTION_POWER_DISCONNECTED") && c6787pD2.e().b.getBoolean("unplug", true)) {
                            c6787pD2.d(EnumC8662wD2.UNPLUGGED);
                        }
                    } else if (iHashCode2 == -1454123155) {
                        if (action2.equals("android.intent.action.SCREEN_ON")) {
                            c6787pD2.d(EnumC8662wD2.SCREEN_ON);
                        }
                    } else if (iHashCode2 == 823795052 && action2.equals("android.intent.action.USER_PRESENT") && c6787pD2.e().a()) {
                        c6787pD2.d(EnumC8662wD2.UNLOCKED);
                    }
                }
                break;
        }
    }
}
