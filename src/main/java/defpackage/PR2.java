package defpackage;

import android.location.Location;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class PR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Location T;
    public final /* synthetic */ QR2 U;
    public final /* synthetic */ C4696hQ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PR2(Location location, QR2 qr2, C4696hQ1 c4696hQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = location;
        this.U = qr2;
        this.V = c4696hQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        PR2 pr2 = new PR2(this.T, this.U, this.V, interfaceC4174fU);
        pr2.S = obj;
        return pr2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c9  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        JSONObject jSONObjectR;
        Throwable th;
        String str2;
        String str3 = "unreachable";
        QR2 qr2 = this.U;
        Location location = this.T;
        Gg3.i(obj);
        try {
            try {
                String str4 = "https://api.open-meteo.com/v1/forecast?latitude=" + location.getLatitude() + "&longitude=" + location.getLongitude() + "&current=temperature_2m,apparent_temperature,relative_humidity_2m,weather_code,wind_speed_10m";
                KT1 kt1 = new KT1();
                kt1.f(str4);
                GU1 gu1F = qr2.b.b(kt1.a()).f();
                C4696hQ1 c4696hQ1 = this.V;
                try {
                    try {
                        if (gu1F.c()) {
                            try {
                                C6026mO1 c6026mO1 = gu1F.U;
                                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                                if (strY == null) {
                                    strY = "";
                                }
                                JSONObject jSONObject = new JSONObject(strY).getJSONObject("current");
                                double dOptDouble = jSONObject.optDouble("temperature_2m");
                                double dOptDouble2 = jSONObject.optDouble("apparent_temperature");
                                int iOptInt = jSONObject.optInt("relative_humidity_2m");
                                str = "_reason";
                                try {
                                    double dOptDouble3 = jSONObject.optDouble("wind_speed_10m");
                                    try {
                                        int iOptInt2 = jSONObject.optInt("weather_code", -1);
                                        if (iOptInt2 == 0) {
                                            str2 = "saaf aasman ☀️";
                                        } else if (iOptInt2 == 1 || iOptInt2 == 2) {
                                            str2 = "halka baadal ⛅";
                                        } else if (iOptInt2 == 3) {
                                            str2 = "ghana baadal ☁️";
                                        } else if (iOptInt2 != 85 && iOptInt2 != 86) {
                                            if (iOptInt2 != 95 && iOptInt2 != 96) {
                                                switch (iOptInt2) {
                                                    case 45:
                                                    case 48:
                                                        str2 = "kohra 🌫️";
                                                        break;
                                                    case 51:
                                                    case 53:
                                                        str2 = "halki boondabaandi 🌦️";
                                                        break;
                                                    case 61:
                                                    case 63:
                                                        str2 = "baarish 🌧️";
                                                        break;
                                                    case 71:
                                                    case 73:
                                                    case 75:
                                                    case 77:
                                                        str2 = "barfbaari ❄️";
                                                        break;
                                                    case 99:
                                                        str2 = "toofan/garaj-chamak ⛈️";
                                                        break;
                                                    default:
                                                        switch (iOptInt2) {
                                                            case 55:
                                                            case 56:
                                                            case 57:
                                                                str2 = "halki boondabaandi 🌦️";
                                                                break;
                                                            default:
                                                                switch (iOptInt2) {
                                                                    case 65:
                                                                    case 66:
                                                                    case 67:
                                                                        str2 = "baarish 🌧️";
                                                                        break;
                                                                    default:
                                                                        switch (iOptInt2) {
                                                                            case 80:
                                                                            case 81:
                                                                            case 82:
                                                                                str2 = "tej baarish 🌧️";
                                                                                break;
                                                                            default:
                                                                                str2 = "mausam";
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                            } else {
                                                str2 = "toofan/garaj-chamak ⛈️";
                                            }
                                        } else {
                                            str2 = "snow showers ❄️";
                                        }
                                        String str5 = "Abhi " + str2 + " hai — " + String.format("%.0f", Arrays.copyOf(new Object[]{new Double(dOptDouble)}, 1)) + "°C (feels like " + String.format("%.0f", Arrays.copyOf(new Object[]{new Double(dOptDouble2)}, 1)) + "°C), humidity " + iOptInt + "%, hawa " + String.format("%.0f", Arrays.copyOf(new Object[]{new Double(dOptDouble3)}, 1)) + " km/h." + (c4696hQ1.O ? " (last known location ke hisaab se — abhi fresh GPS fix nahi mila.)" : "");
                                        try {
                                            GD0 gd0 = MayaForegroundService.T5;
                                            GD0.f(str5);
                                        } catch (Throwable unused) {
                                        }
                                        jSONObjectR = new JSONObject();
                                        jSONObjectR.put("success", true);
                                        jSONObjectR.put("message", str5);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        th = th;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            AbstractC8254uh3.a(gu1F, th);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str = "_reason";
                            }
                        } else {
                            jSONObjectR = new JSONObject();
                            jSONObjectR.put("success", false);
                            jSONObjectR.put("message", "Weather service abhi reply nahi de raha.");
                            if (!AbstractC8011tn2.o("unreachable")) {
                                jSONObjectR.put("_reason", "unreachable");
                            }
                        }
                        AbstractC8254uh3.a(gu1F, null);
                        return jSONObjectR;
                    } catch (Throwable th6) {
                        th = th6;
                        str = "_reason";
                        str3 = "unreachable";
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = "_reason";
                }
            } catch (Exception e) {
                e = e;
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Weather laane me dikkat: ", e.getMessage()), false);
                if (!AbstractC8011tn2.o(str3)) {
                    jSONObjectR.put(str, str3);
                }
            }
        } catch (Exception e2) {
            e = e2;
            str = "_reason";
            str3 = "unreachable";
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Weather laane me dikkat: ", e.getMessage()), false);
            if (!AbstractC8011tn2.o(str3)) {
                jSONObjectR.put(str, str3);
            }
        }
    }
}
