package defpackage;

import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class IX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ND2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IX2(ND2 nd2, String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nd2;
        this.T = str;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IX2(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[Catch: IOException -> 0x0051, HX2 -> 0x0053, TryCatch #2 {HX2 -> 0x0053, IOException -> 0x0051, blocks: (B:6:0x001f, B:14:0x0037, B:17:0x0041, B:27:0x0070, B:22:0x0055, B:24:0x005e, B:25:0x0067, B:28:0x0089), top: B:37:0x001f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0070, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        JSONObject jSONObjectG;
        String str = this.T;
        Gg3.i(obj);
        ND2 nd2 = this.S;
        if (AbstractC8011tn2.o((String) nd2.e)) {
            return AbstractC0094Ax.r("success", "message", "YouTube analysis ke liye ek API key chahiye — Settings > Advanced me 'YouTube API key' daal do (YouTube Data API v3 enabled wala).", false);
        }
        try {
            int iHashCode = str.hashCode();
            JSONObject jSONObject = this.U;
            if (iHashCode != 1407688895) {
                if (iHashCode != 1524423239) {
                    if (iHashCode == 1574283680 && str.equals("youtube_recent_videos")) {
                        jSONObjectG = ND2.f(nd2, jSONObject.optString("channel"), jSONObject.optInt("max", 5));
                    } else {
                        String str2 = "Unknown tool: " + str;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", false);
                        jSONObject2.put("message", str2);
                        jSONObjectG = jSONObject2;
                    }
                } else if (str.equals("youtube_channel_stats")) {
                    jSONObjectG = ND2.d(nd2, jSONObject.optString("channel"));
                } else {
                    String str3 = "Unknown tool: " + str;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("success", false);
                    jSONObject3.put("message", str3);
                    jSONObjectG = jSONObject3;
                }
            } else if (str.equals("youtube_video_stats")) {
                jSONObjectG = ND2.g(nd2, jSONObject.getString("video"));
            } else {
                String str4 = "Unknown tool: " + str;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("success", false);
                jSONObject4.put("message", str4);
                jSONObjectG = jSONObject4;
            }
            return jSONObjectG;
        } catch (HX2 e) {
            String message = e.getMessage();
            if (message == null) {
                message = "YouTube API error.";
            }
            return AbstractC0094Ax.r("success", "message", message, false);
        } catch (IOException e2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Internet ya YouTube tak nahi pahunch payi (", e2.getMessage(), ")."), false);
        }
    }
}
