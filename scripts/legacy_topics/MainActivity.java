package itsmcqsapp.com.computerscience;

/* Trimmed to case statements only, extracted for topic-range parsing. */

public class MainActivity extends Activity {
    protected void onCreate(Bundle bundle) {
        String str = this.CASE_VALUE;
        switch (str) {
            case "1":
                this.topics = getResources().getStringArray(R.array.topics_comp_basics);
                break;
            case "2":
                this.topics = getResources().getStringArray(R.array.topics_networking);
                break;
            case "3":
                this.topics = getResources().getStringArray(R.array.topics_os);
                break;
            case "4":
                this.topics = getResources().getStringArray(R.array.topics_ds);
                break;
            case "5":
                this.topics = getResources().getStringArray(R.array.topics_cplusplus);
                break;
            case "6":
                this.topics = getResources().getStringArray(R.array.topics_se);
                break;
            case "7":
                this.topics = getResources().getStringArray(R.array.topics_oop);
                break;
            case "8":
                this.topics = getResources().getStringArray(R.array.topics_java);
                break;
            case "9":
                this.topics = getResources().getStringArray(R.array.topics_db);
                break;
            case "10":
                this.topics = getResources().getStringArray(R.array.topics_coa);
                break;
            case "11":
                this.topics = getResources().getStringArray(R.array.topics_dld);
                break;
            case "12":
                this.topics = getResources().getStringArray(R.array.topics_cybersec);
                break;
            case "13":
                this.topics = getResources().getStringArray(R.array.topics_ai);
                break;
            case "14":
                this.topics = getResources().getStringArray(R.array.topics_html);
                break;
            case "15":
                this.topics = getResources().getStringArray(R.array.topics_microprocessors);
                break;
            case "16":
                this.topics = getResources().getStringArray(R.array.topics_embeddedsys);
                break;
            case "17":
                this.topics = getResources().getStringArray(R.array.topics_automata);
                break;
            case "18":
                this.topics = getResources().getStringArray(R.array.topics_iot);
                break;
            case "19":
                this.topics = getResources().getStringArray(R.array.topics_networksecurity);
                break;
            case "20":
                this.topics = getResources().getStringArray(R.array.topics_cloudcomputing);
                break;
            case "21":
                this.topics = getResources().getStringArray(R.array.topics_mathbasics);
                break;
            case "22":
                this.topics = getResources().getStringArray(R.array.topics_professionalcommunication);
                break;
            case "23":
                this.topics = getResources().getStringArray(R.array.topics_compilerdesign);
                break;
            case "24":
                this.topics = getResources().getStringArray(R.array.topics_reasoning);
                break;
            case "25":
                this.topics = getResources().getStringArray(R.array.topics_biotechnology);
                break;
            case "304":
                this.topics = getResources().getStringArray(R.array.topics_ict_gatecseit);
                break;
            case "305":
                this.topics = getResources().getStringArray(R.array.topics_MS_Office);
                break;
            case "306":
                this.topics = getResources().getStringArray(R.array.topics_OSArchitecture);
                break;
            case "307":
                this.topics = getResources().getStringArray(R.array.topics_compfundamentals_pakmcqstest);
                break;
            case "308":
                this.topics = getResources().getStringArray(R.array.topics_importantcompmcqs_upsc_mcqsmate);
                break;
            case "309":
                this.topics = getResources().getStringArray(R.array.topics_computerscienceandengineering_mcqsmate);
                break;
        }

        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                String str2 = MainActivity.this.CASE_VALUE;
                switch (str2) {
                    case "1":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "100";
                                break;
                            case 1:
                                MainActivity.this.START = "101";
                                MainActivity.this.END = "300";
                                break;
                            case 2:
                                MainActivity.this.START = "301";
                                MainActivity.this.END = "459";
                                break;
                            case 3:
                                MainActivity.this.START = "460";
                                MainActivity.this.END = "559";
                                break;
                            case 4:
                                MainActivity.this.START = "560";
                                MainActivity.this.END = "642";
                                break;
                            case 5:
                                MainActivity.this.START = "643";
                                MainActivity.this.END = "742";
                                break;
                            case 6:
                                MainActivity.this.START = "743";
                                MainActivity.this.END = "834";
                                break;
                            case 7:
                                MainActivity.this.START = "835";
                                MainActivity.this.END = "1034";
                                break;
                            case 8:
                                MainActivity.this.START = "1035";
                                MainActivity.this.END = "1178";
                                break;
                            case 9:
                                MainActivity.this.START = "1179";
                                MainActivity.this.END = "1225";
                                break;
                            case 10:
                                MainActivity.this.START = "1226";
                                MainActivity.this.END = "1272";
                                break;
                            case 11:
                                MainActivity.this.START = "1273";
                                MainActivity.this.END = "1322";
                                break;
                            case 12:
                                MainActivity.this.START = "1323";
                                MainActivity.this.END = "1370";
                                break;
                            case 13:
                                MainActivity.this.START = "1371";
                                MainActivity.this.END = "1390";
                                break;
                            case 14:
                                MainActivity.this.START = "1391";
                                MainActivity.this.END = "1469";
                                break;
                            case 15:
                                MainActivity.this.START = "1470";
                                MainActivity.this.END = "1508";
                                break;
                            case 16:
                                MainActivity.this.START = "1509";
                                MainActivity.this.END = "1558";
                                break;
                            case 17:
                                MainActivity.this.START = "1559";
                                MainActivity.this.END = "1597";
                                break;
                            case 18:
                                MainActivity.this.START = "1598";
                                MainActivity.this.END = "1645";
                                break;
                            case 19:
                                MainActivity.this.START = "1646";
                                MainActivity.this.END = "1694";
                                break;
                            case 20:
                                MainActivity.this.START = "1695";
                                MainActivity.this.END = "1744";
                                break;
                            case 21:
                                MainActivity.this.START = "1745";
                                MainActivity.this.END = "1814";
                                break;
                            case 22:
                                MainActivity.this.START = "1815";
                                MainActivity.this.END = "1864";
                                break;
                            case 23:
                                MainActivity.this.START = "1865";
                                MainActivity.this.END = "1914";
                                break;
                            case 24:
                                MainActivity.this.START = "1915";
                                MainActivity.this.END = "1953";
                                break;
                            case 25:
                                MainActivity.this.START = "1954";
                                MainActivity.this.END = "2022";
                                break;
                            case 26:
                                MainActivity.this.START = "2023";
                                MainActivity.this.END = "2092";
                                break;
                            case 27:
                                MainActivity.this.START = "2093";
                                MainActivity.this.END = "2138";
                                break;
                            case 28:
                                MainActivity.this.START = "2139";
                                MainActivity.this.END = "3341";
                                break;
                            case 29:
                                MainActivity.this.START = "3342";
                                MainActivity.this.END = "4545";
                                break;
                            case 30:
                                MainActivity.this.START = "4546";
                                MainActivity.this.END = "5307";
                                break;
                            case 31:
                                MainActivity.this.START = "5308";
                                MainActivity.this.END = "6042";
                                break;
                            case 32:
                                MainActivity.this.START = "6043";
                                MainActivity.this.END = "6779";
                                break;
                            case 33:
                                MainActivity.this.START = "6780";
                                MainActivity.this.END = "7529";
                                break;
                            case 34:
                                MainActivity.this.START = "7530";
                                MainActivity.this.END = "8275";
                                break;
                            case 35:
                                MainActivity.this.START = "8276";
                                MainActivity.this.END = "9057";
                                break;
                            case 36:
                                MainActivity.this.START = "9058";
                                MainActivity.this.END = "9285";
                                break;
                            case 37:
                                MainActivity.this.START = "9286";
                                MainActivity.this.END = "9307";
                                break;
                            case 38:
                                MainActivity.this.START = "9308";
                                MainActivity.this.END = "9704";
                                break;
                            case 39:
                                MainActivity.this.START = "9705";
                                MainActivity.this.END = "9766";
                                break;
                            case 40:
                                MainActivity.this.START = "9767";
                                MainActivity.this.END = "9856";
                                break;
                            case 41:
                                MainActivity.this.START = "9857";
                                MainActivity.this.END = "9918";
                                break;
                            case 42:
                                MainActivity.this.START = "9919";
                                MainActivity.this.END = "10002";
                                break;
                            case 43:
                                MainActivity.this.START = "10003";
                                MainActivity.this.END = "10079";
                                break;
                            case 44:
                                MainActivity.this.START = "10080";
                                MainActivity.this.END = "10164";
                                break;
                            case 45:
                                MainActivity.this.START = "10165";
                                MainActivity.this.END = "11356";
                                break;
                        }
                        break;
                    case "2":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "31";
                                break;
                            case 1:
                                MainActivity.this.START = "32";
                                MainActivity.this.END = "79";
                                break;
                            case 2:
                                MainActivity.this.START = "80";
                                MainActivity.this.END = "112";
                                break;
                            case 3:
                                MainActivity.this.START = "113";
                                MainActivity.this.END = "160";
                                break;
                            case 4:
                                MainActivity.this.START = "161";
                                MainActivity.this.END = "194";
                                break;
                            case 5:
                                MainActivity.this.START = "195";
                                MainActivity.this.END = "219";
                                break;
                            case 6:
                                MainActivity.this.START = "220";
                                MainActivity.this.END = "247";
                                break;
                            case 7:
                                MainActivity.this.START = "248";
                                MainActivity.this.END = "277";
                                break;
                            case 8:
                                MainActivity.this.START = "278";
                                MainActivity.this.END = "308";
                                break;
                            case 9:
                                MainActivity.this.START = "309";
                                MainActivity.this.END = "342";
                                break;
                            case 10:
                                MainActivity.this.START = "343";
                                MainActivity.this.END = "388";
                                break;
                            case 11:
                                MainActivity.this.START = "389";
                                MainActivity.this.END = "426";
                                break;
                            case 12:
                                MainActivity.this.START = "427";
                                MainActivity.this.END = "468";
                                break;
                            case 13:
                                MainActivity.this.START = "469";
                                MainActivity.this.END = "509";
                                break;
                            case 14:
                                MainActivity.this.START = "510";
                                MainActivity.this.END = "547";
                                break;
                            case 15:
                                MainActivity.this.START = "548";
                                MainActivity.this.END = "585";
                                break;
                            case 16:
                                MainActivity.this.START = "586";
                                MainActivity.this.END = "624";
                                break;
                            case 17:
                                MainActivity.this.START = "625";
                                MainActivity.this.END = "658";
                                break;
                            case 18:
                                MainActivity.this.START = "659";
                                MainActivity.this.END = "681";
                                break;
                            case 19:
                                MainActivity.this.START = "682";
                                MainActivity.this.END = "703";
                                break;
                            case 20:
                                MainActivity.this.START = "704";
                                MainActivity.this.END = "737";
                                break;
                            case 21:
                                MainActivity.this.START = "738";
                                MainActivity.this.END = "804";
                                break;
                            case 22:
                                MainActivity.this.START = "805";
                                MainActivity.this.END = "881";
                                break;
                            case 23:
                                MainActivity.this.START = "882";
                                MainActivity.this.END = "926";
                                break;
                            case 24:
                                MainActivity.this.START = "927";
                                MainActivity.this.END = "953";
                                break;
                            case 25:
                                MainActivity.this.START = "954";
                                MainActivity.this.END = "1006";
                                break;
                            case 26:
                                MainActivity.this.START = "1007";
                                MainActivity.this.END = "1036";
                                break;
                            case 27:
                                MainActivity.this.START = "1037";
                                MainActivity.this.END = "1068";
                                break;
                            case 28:
                                MainActivity.this.START = "1069";
                                MainActivity.this.END = "1099";
                                break;
                            case 29:
                                MainActivity.this.START = "1100";
                                MainActivity.this.END = "1128";
                                break;
                            case 30:
                                MainActivity.this.START = "1129";
                                MainActivity.this.END = "1162";
                                break;
                            case 31:
                                MainActivity.this.START = "1163";
                                MainActivity.this.END = "1194";
                                break;
                            case 32:
                                MainActivity.this.START = "1195";
                                MainActivity.this.END = "1212";
                                break;
                            case 33:
                                MainActivity.this.START = "1213";
                                MainActivity.this.END = "1225";
                                break;
                            case 34:
                                MainActivity.this.START = "1226";
                                MainActivity.this.END = "1235";
                                break;
                            case 35:
                                MainActivity.this.START = "1236";
                                MainActivity.this.END = "1248";
                                break;
                            case 36:
                                MainActivity.this.START = "1249";
                                MainActivity.this.END = "1261";
                                break;
                            case 37:
                                MainActivity.this.START = "1262";
                                MainActivity.this.END = "1281";
                                break;
                            case 38:
                                MainActivity.this.START = "1282";
                                MainActivity.this.END = "1297";
                                break;
                            case 39:
                                MainActivity.this.START = "1298";
                                MainActivity.this.END = "1314";
                                break;
                            case 40:
                                MainActivity.this.START = "1315";
                                MainActivity.this.END = "1330";
                                break;
                            case 41:
                                MainActivity.this.START = "1331";
                                MainActivity.this.END = "1346";
                                break;
                            case 42:
                                MainActivity.this.START = "1347";
                                MainActivity.this.END = "1362";
                                break;
                            case 43:
                                MainActivity.this.START = "1363";
                                MainActivity.this.END = "1374";
                                break;
                            case 44:
                                MainActivity.this.START = "1375";
                                MainActivity.this.END = "1391";
                                break;
                            case 45:
                                MainActivity.this.START = "1392";
                                MainActivity.this.END = "1443";
                                break;
                            case 46:
                                MainActivity.this.START = "1444";
                                MainActivity.this.END = "1483";
                                break;
                            case 47:
                                MainActivity.this.START = "1484";
                                MainActivity.this.END = "1534";
                                break;
                            case 48:
                                MainActivity.this.START = "1535";
                                MainActivity.this.END = "1676";
                                break;
                            case 49:
                                MainActivity.this.START = "1677";
                                MainActivity.this.END = "1716";
                                break;
                            case 50:
                                MainActivity.this.START = "1717";
                                MainActivity.this.END = "1757";
                                break;
                            case 51:
                                MainActivity.this.START = "1758";
                                MainActivity.this.END = "1849";
                                break;
                            case 52:
                                MainActivity.this.START = "1850";
                                MainActivity.this.END = "1944";
                                break;
                            case 53:
                                MainActivity.this.START = "1945";
                                MainActivity.this.END = "2017";
                                break;
                            case 54:
                                MainActivity.this.START = "2018";
                                MainActivity.this.END = "2087";
                                break;
                            case 55:
                                MainActivity.this.START = "2088";
                                MainActivity.this.END = "2127";
                                break;
                            case 56:
                                MainActivity.this.START = "2128";
                                MainActivity.this.END = "3627";
                                break;
                            case 57:
                                MainActivity.this.START = "3628";
                                MainActivity.this.END = "5127";
                                break;
                            case 58:
                                MainActivity.this.START = "5128";
                                MainActivity.this.END = "6627";
                                break;
                            case 59:
                                MainActivity.this.START = "6628";
                                MainActivity.this.END = "8127";
                                break;
                            case 60:
                                MainActivity.this.START = "8128";
                                MainActivity.this.END = "10514";
                                break;
                            case 61:
                                MainActivity.this.START = "10515";
                                MainActivity.this.END = "11133";
                                break;
                        }
                        break;
                    case "3":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "70";
                                break;
                            case 1:
                                MainActivity.this.START = "71";
                                MainActivity.this.END = "90";
                                break;
                            case 2:
                                MainActivity.this.START = "91";
                                MainActivity.this.END = "136";
                                break;
                            case 3:
                                MainActivity.this.START = "137";
                                MainActivity.this.END = "190";
                                break;
                            case 4:
                                MainActivity.this.START = "191";
                                MainActivity.this.END = "244";
                                break;
                            case 5:
                                MainActivity.this.START = "245";
                                MainActivity.this.END = "337";
                                break;
                            case 6:
                                MainActivity.this.START = "338";
                                MainActivity.this.END = "372";
                                break;
                            case 7:
                                MainActivity.this.START = "373";
                                MainActivity.this.END = "420";
                                break;
                            case 8:
                                MainActivity.this.START = "421";
                                MainActivity.this.END = "483";
                                break;
                            case 9:
                                MainActivity.this.START = "484";
                                MainActivity.this.END = "546";
                                break;
                            case 10:
                                MainActivity.this.START = "547";
                                MainActivity.this.END = "702";
                                break;
                            case 11:
                                MainActivity.this.START = "703";
                                MainActivity.this.END = "845";
                                break;
                            case 12:
                                MainActivity.this.START = "846";
                                MainActivity.this.END = "931";
                                break;
                            case 13:
                                MainActivity.this.START = "932";
                                MainActivity.this.END = "993";
                                break;
                            case 14:
                                MainActivity.this.START = "994";
                                MainActivity.this.END = "1084";
                                break;
                            case 15:
                                MainActivity.this.START = "1085";
                                MainActivity.this.END = "1884";
                                break;
                            case 16:
                                MainActivity.this.START = "1885";
                                MainActivity.this.END = "2684";
                                break;
                            case 17:
                                MainActivity.this.START = "2685";
                                MainActivity.this.END = "3484";
                                break;
                            case 18:
                                MainActivity.this.START = "3485";
                                MainActivity.this.END = "4284";
                                break;
                            case 19:
                                MainActivity.this.START = "4285";
                                MainActivity.this.END = "4982";
                                break;
                        }
                        break;
                    case "4":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "35";
                                break;
                            case 1:
                                MainActivity.this.START = "36";
                                MainActivity.this.END = "73";
                                break;
                            case 2:
                                MainActivity.this.START = "74";
                                MainActivity.this.END = "85";
                                break;
                            case 3:
                                MainActivity.this.START = "86";
                                MainActivity.this.END = "101";
                            case 4:
                                MainActivity.this.START = "102";
                                MainActivity.this.END = "119";
                                break;
                            case 5:
                                MainActivity.this.START = "120";
                                MainActivity.this.END = "211";
                                break;
                            case 6:
                                MainActivity.this.START = "212";
                                MainActivity.this.END = "234";
                                break;
                            case 7:
                                MainActivity.this.START = "235";
                                MainActivity.this.END = "250";
                                break;
                            case 8:
                                MainActivity.this.START = "251";
                                MainActivity.this.END = "277";
                                break;
                            case 9:
                                MainActivity.this.START = "278";
                                MainActivity.this.END = "293";
                                break;
                            case 10:
                                MainActivity.this.START = "294";
                                MainActivity.this.END = "326";
                                break;
                            case 11:
                                MainActivity.this.START = "327";
                                MainActivity.this.END = "340";
                                break;
                            case 12:
                                MainActivity.this.START = "341";
                                MainActivity.this.END = "369";
                                break;
                            case 13:
                                MainActivity.this.START = "370";
                                MainActivity.this.END = "401";
                                break;
                            case 14:
                                MainActivity.this.START = "402";
                                MainActivity.this.END = "432";
                                break;
                            case 15:
                                MainActivity.this.START = "433";
                                MainActivity.this.END = "456";
                                break;
                            case 16:
                                MainActivity.this.START = "457";
                                MainActivity.this.END = "489";
                                break;
                            case 17:
                                MainActivity.this.START = "490";
                                MainActivity.this.END = "519";
                                break;
                            case 18:
                                MainActivity.this.START = "520";
                                MainActivity.this.END = "544";
                                break;
                            case 19:
                                MainActivity.this.START = "545";
                                MainActivity.this.END = "562";
                                break;
                            case 20:
                                MainActivity.this.START = "563";
                                MainActivity.this.END = "575";
                                break;
                            case 21:
                                MainActivity.this.START = "576";
                                MainActivity.this.END = "601";
                                break;
                            case 22:
                                MainActivity.this.START = "602";
                                MainActivity.this.END = "625";
                                break;
                            case 23:
                                MainActivity.this.START = "626";
                                MainActivity.this.END = "642";
                                break;
                            case 24:
                                MainActivity.this.START = "643";
                                MainActivity.this.END = "659";
                                break;
                            case 25:
                                MainActivity.this.START = "660";
                                MainActivity.this.END = "687";
                                break;
                            case 26:
                                MainActivity.this.START = "688";
                                MainActivity.this.END = "722";
                                break;
                            case 27:
                                MainActivity.this.START = "723";
                                MainActivity.this.END = "760";
                                break;
                            case 28:
                                MainActivity.this.START = "761";
                                MainActivity.this.END = "884";
                                break;
                            case 29:
                                MainActivity.this.START = "885";
                                MainActivity.this.END = "966";
                                break;
                            case 30:
                                MainActivity.this.START = "967";
                                MainActivity.this.END = "1039";
                                break;
                            case 31:
                                MainActivity.this.START = "1040";
                                MainActivity.this.END = "1470";
                                break;
                            case 32:
                                MainActivity.this.START = "1471";
                                MainActivity.this.END = "1489";
                                break;
                            case 33:
                                MainActivity.this.START = "1490";
                                MainActivity.this.END = "1551";
                                break;
                            case 34:
                                MainActivity.this.START = "1552";
                                MainActivity.this.END = "1595";
                                break;
                            case 35:
                                MainActivity.this.START = "1596";
                                MainActivity.this.END = "1639";
                                break;
                            case 36:
                                MainActivity.this.START = "1640";
                                MainActivity.this.END = "1658";
                                break;
                            case 37:
                                MainActivity.this.START = "1659";
                                MainActivity.this.END = "1721";
                                break;
                            case 38:
                                MainActivity.this.START = "1722";
                                MainActivity.this.END = "1759";
                                break;
                            case 39:
                                MainActivity.this.START = "1760";
                                MainActivity.this.END = "1842";
                                break;
                        }
                        break;
                    case "9":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "59";
                                break;
                            case 1:
                                MainActivity.this.START = "60";
                                MainActivity.this.END = "98";
                                break;
                            case 2:
                                MainActivity.this.START = "99";
                                MainActivity.this.END = "172";
                                break;
                            case 3:
                                MainActivity.this.START = "173";
                                MainActivity.this.END = "343";
                                break;
                            case 4:
                                MainActivity.this.START = "344";
                                MainActivity.this.END = "352";
                                break;
                            case 5:
                                MainActivity.this.START = "353";
                                MainActivity.this.END = "598";
                                break;
                            case 6:
                                MainActivity.this.START = "599";
                                MainActivity.this.END = "731";
                                break;
                            case 7:
                                MainActivity.this.START = "732";
                                MainActivity.this.END = "844";
                                break;
                            case 8:
                                MainActivity.this.START = "845";
                                MainActivity.this.END = "924";
                                break;
                            case 9:
                                MainActivity.this.START = "925";
                                MainActivity.this.END = "974";
                                break;
                            case 10:
                                MainActivity.this.START = "975";
                                MainActivity.this.END = "1063";
                                break;
                            case 11:
                                MainActivity.this.START = "1064";
                                MainActivity.this.END = "1142";
                                break;
                            case 12:
                                MainActivity.this.START = "1143";
                                MainActivity.this.END = "1221";
                                break;
                            case 13:
                                MainActivity.this.START = "1222";
                                MainActivity.this.END = "1291";
                                break;
                            case 14:
                                MainActivity.this.START = "1292";
                                MainActivity.this.END = "1321";
                                break;
                            case 15:
                                MainActivity.this.START = "1322";
                                MainActivity.this.END = "1351";
                                break;
                            case 16:
                                MainActivity.this.START = "1352";
                                MainActivity.this.END = "1381";
                                break;
                            case 17:
                                MainActivity.this.START = "1382";
                                MainActivity.this.END = "1495";
                                break;
                            case 18:
                                MainActivity.this.START = "1496";
                                MainActivity.this.END = "1534";
                                break;
                            case 19:
                                MainActivity.this.START = "1535";
                                MainActivity.this.END = "1572";
                                break;
                        }
                        break;
                    case "10":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "39";
                                break;
                            case 1:
                                MainActivity.this.START = "40";
                                MainActivity.this.END = "123";
                                break;
                            case 2:
                                MainActivity.this.START = "124";
                                MainActivity.this.END = "160";
                                break;
                            case 3:
                                MainActivity.this.START = "161";
                                MainActivity.this.END = "175";
                                break;
                            case 4:
                                MainActivity.this.START = "176";
                                MainActivity.this.END = "195";
                                break;
                            case 5:
                                MainActivity.this.START = "196";
                                MainActivity.this.END = "215";
                                break;
                            case 6:
                                MainActivity.this.START = "216";
                                MainActivity.this.END = "235";
                                break;
                            case 7:
                                MainActivity.this.START = "236";
                                MainActivity.this.END = "248";
                                break;
                            case 8:
                                MainActivity.this.START = "249";
                                MainActivity.this.END = "268";
                                break;
                            case 9:
                                MainActivity.this.START = "269";
                                MainActivity.this.END = "291";
                                break;
                            case 10:
                                MainActivity.this.START = "292";
                                MainActivity.this.END = "306";
                                break;
                            case 11:
                                MainActivity.this.START = "307";
                                MainActivity.this.END = "326";
                                break;
                            case 12:
                                MainActivity.this.START = "327";
                                MainActivity.this.END = "336";
                                break;
                            case 13:
                                MainActivity.this.START = "337";
                                MainActivity.this.END = "361";
                                break;
                            case 14:
                                MainActivity.this.START = "362";
                                MainActivity.this.END = "381";
                                break;
                            case 15:
                                MainActivity.this.START = "382";
                                MainActivity.this.END = "401";
                                break;
                            case 16:
                                MainActivity.this.START = "402";
                                MainActivity.this.END = "416";
                                break;
                            case 17:
                                MainActivity.this.START = "417";
                                MainActivity.this.END = "426";
                                break;
                            case 18:
                                MainActivity.this.START = "427";
                                MainActivity.this.END = "436";
                                break;
                            case 19:
                                MainActivity.this.START = "437";
                                MainActivity.this.END = "446";
                                break;
                            case 20:
                                MainActivity.this.START = "447";
                                MainActivity.this.END = "456";
                                break;
                            case 21:
                                MainActivity.this.START = "457";
                                MainActivity.this.END = "466";
                                break;
                            case 22:
                                MainActivity.this.START = "467";
                                MainActivity.this.END = "476";
                                break;
                            case 23:
                                MainActivity.this.START = "477";
                                MainActivity.this.END = "486";
                                break;
                            case 24:
                                MainActivity.this.START = "487";
                                MainActivity.this.END = "506";
                                break;
                            case 25:
                                MainActivity.this.START = "507";
                                MainActivity.this.END = "526";
                                break;
                            case 26:
                                MainActivity.this.START = "527";
                                MainActivity.this.END = "536";
                                break;
                            case 27:
                                MainActivity.this.START = "537";
                                MainActivity.this.END = "556";
                                break;
                            case 28:
                                MainActivity.this.START = "557";
                                MainActivity.this.END = "586";
                                break;
                            case 29:
                                MainActivity.this.START = "587";
                                MainActivity.this.END = "606";
                                break;
                            case 30:
                                MainActivity.this.START = "607";
                                MainActivity.this.END = "626";
                                break;
                            case 31:
                                MainActivity.this.START = "627";
                                MainActivity.this.END = "641";
                                break;
                            case 32:
                                MainActivity.this.START = "642";
                                MainActivity.this.END = "667";
                                break;
                            case 33:
                                MainActivity.this.START = "668";
                                MainActivity.this.END = "717";
                                break;
                            case 34:
                                MainActivity.this.START = "718";
                                MainActivity.this.END = "760";
                                break;
                        }
                        break;
                    case "11":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "52";
                                break;
                            case 1:
                                MainActivity.this.START = "53";
                                MainActivity.this.END = "140";
                                break;
                            case 2:
                                MainActivity.this.START = "141";
                                MainActivity.this.END = "190";
                                break;
                            case 3:
                                MainActivity.this.START = "191";
                                MainActivity.this.END = "198";
                                break;
                            case 4:
                                MainActivity.this.START = "199";
                                MainActivity.this.END = "215";
                                break;
                            case 5:
                                MainActivity.this.START = "216";
                                MainActivity.this.END = "226";
                                break;
                            case 6:
                                MainActivity.this.START = "227";
                                MainActivity.this.END = "255";
                                break;
                            case 7:
                                MainActivity.this.START = "256";
                                MainActivity.this.END = "278";
                                break;
                            case 8:
                                MainActivity.this.START = "279";
                                MainActivity.this.END = "322";
                                break;
                            case 9:
                                MainActivity.this.START = "323";
                                MainActivity.this.END = "363";
                                break;
                            case 10:
                                MainActivity.this.START = "364";
                                MainActivity.this.END = "422";
                                break;
                            case 11:
                                MainActivity.this.START = "423";
                                MainActivity.this.END = "462";
                                break;
                            case 12:
                                MainActivity.this.START = "463";
                                MainActivity.this.END = "492";
                                break;
                            case 13:
                                MainActivity.this.START = "493";
                                MainActivity.this.END = "568";
                                break;
                            case 14:
                                MainActivity.this.START = "569";
                                MainActivity.this.END = "633";
                                break;
                            case 15:
                                MainActivity.this.START = "634";
                                MainActivity.this.END = "675";
                                break;
                            case 16:
                                MainActivity.this.START = "676";
                                MainActivity.this.END = "700";
                                break;
                            case 17:
                                MainActivity.this.START = "701";
                                MainActivity.this.END = "718";
                                break;
                            case 18:
                                MainActivity.this.START = "719";
                                MainActivity.this.END = "734";
                                break;
                            case 19:
                                MainActivity.this.START = "735";
                                MainActivity.this.END = "747";
                                break;
                            case 20:
                                MainActivity.this.START = "748";
                                MainActivity.this.END = "772";
                                break;
                        }
                        break;
                    case "12":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "29";
                                break;
                            case 1:
                                MainActivity.this.START = "30";
                                MainActivity.this.END = "69";
                                break;
                            case 2:
                                MainActivity.this.START = "70";
                                MainActivity.this.END = "91";
                                break;
                            case 3:
                                MainActivity.this.START = "92";
                                MainActivity.this.END = "106";
                                break;
                            case 4:
                                MainActivity.this.START = "107";
                                MainActivity.this.END = "128";
                                break;
                            case 5:
                                MainActivity.this.START = "129";
                                MainActivity.this.END = "158";
                                break;
                            case 6:
                                MainActivity.this.START = "159";
                                MainActivity.this.END = "184";
                                break;
                            case 7:
                                MainActivity.this.START = "185";
                                MainActivity.this.END = "213";
                                break;
                            case 8:
                                MainActivity.this.START = "214";
                                MainActivity.this.END = "241";
                                break;
                            case 9:
                                MainActivity.this.START = "242";
                                MainActivity.this.END = "261";
                                break;
                            case 10:
                                MainActivity.this.START = "262";
                                MainActivity.this.END = "314";
                                break;
                            case 11:
                                MainActivity.this.START = "315";
                                MainActivity.this.END = "366";
                                break;
                            case 12:
                                MainActivity.this.START = "367";
                                MainActivity.this.END = "393";
                                break;
                            case 13:
                                MainActivity.this.START = "394";
                                MainActivity.this.END = "407";
                                break;
                            case 14:
                                MainActivity.this.START = "408";
                                MainActivity.this.END = "446";
                                break;
                            case 15:
                                MainActivity.this.START = "447";
                                MainActivity.this.END = "463";
                                break;
                            case 16:
                                MainActivity.this.START = "464";
                                MainActivity.this.END = "493";
                                break;
                            case 17:
                                MainActivity.this.START = "494";
                                MainActivity.this.END = "522";
                                break;
                            case 18:
                                MainActivity.this.START = "523";
                                MainActivity.this.END = "552";
                                break;
                            case 19:
                                MainActivity.this.START = "553";
                                MainActivity.this.END = "578";
                                break;
                            case 20:
                                MainActivity.this.START = "579";
                                MainActivity.this.END = "619";
                                break;
                            case 21:
                                MainActivity.this.START = "620";
                                MainActivity.this.END = "677";
                                break;
                            case 22:
                                MainActivity.this.START = "678";
                                MainActivity.this.END = "708";
                                break;
                            case 23:
                                MainActivity.this.START = "709";
                                MainActivity.this.END = "754";
                                break;
                            case 24:
                                MainActivity.this.START = "755";
                                MainActivity.this.END = "780";
                                break;
                            case 25:
                                MainActivity.this.START = "781";
                                MainActivity.this.END = "808";
                                break;
                            case 26:
                                MainActivity.this.START = "809";
                                MainActivity.this.END = "833";
                                break;
                            case 27:
                                MainActivity.this.START = "834";
                                MainActivity.this.END = "848";
                                break;
                            case 28:
                                MainActivity.this.START = "849";
                                MainActivity.this.END = "870";
                                break;
                            case 29:
                                MainActivity.this.START = "871";
                                MainActivity.this.END = "884";
                                break;
                            case 30:
                                MainActivity.this.START = "885";
                                MainActivity.this.END = "938";
                                break;
                            case 31:
                                MainActivity.this.START = "939";
                                MainActivity.this.END = "973";
                                break;
                        }
                        break;
                    case "13":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "43";
                                break;
                            case 1:
                                MainActivity.this.START = "44";
                                MainActivity.this.END = "65";
                                break;
                            case 2:
                                MainActivity.this.START = "66";
                                MainActivity.this.END = "106";
                                break;
                            case 3:
                                MainActivity.this.START = "107";
                                MainActivity.this.END = "123";
                                break;
                            case 4:
                                MainActivity.this.START = "124";
                                MainActivity.this.END = "176";
                                break;
                            case 5:
                                MainActivity.this.START = "177";
                                MainActivity.this.END = "190";
                                break;
                            case 6:
                                MainActivity.this.START = "191";
                                MainActivity.this.END = "216";
                                break;
                            case 7:
                                MainActivity.this.START = "217";
                                MainActivity.this.END = "239";
                                break;
                            case 8:
                                MainActivity.this.START = "240";
                                MainActivity.this.END = "268";
                                break;
                            case 9:
                                MainActivity.this.START = "269";
                                MainActivity.this.END = "298";
                                break;
                            case 10:
                                MainActivity.this.START = "299";
                                MainActivity.this.END = "325";
                                break;
                            case 11:
                                MainActivity.this.START = "326";
                                MainActivity.this.END = "345";
                                break;
                            case 12:
                                MainActivity.this.START = "346";
                                MainActivity.this.END = "362";
                                break;
                            case 13:
                                MainActivity.this.START = "363";
                                MainActivity.this.END = "381";
                                break;
                            case 14:
                                MainActivity.this.START = "382";
                                MainActivity.this.END = "408";
                                break;
                            case 15:
                                MainActivity.this.START = "409";
                                MainActivity.this.END = "457";
                                break;
                            case 16:
                                MainActivity.this.START = "458";
                                MainActivity.this.END = "493";
                                break;
                            case 17:
                                MainActivity.this.START = "494";
                                MainActivity.this.END = "516";
                                break;
                            case 18:
                                MainActivity.this.START = "517";
                                MainActivity.this.END = "536";
                                break;
                            case 19:
                                MainActivity.this.START = "537";
                                MainActivity.this.END = "566";
                                break;
                            case 20:
                                MainActivity.this.START = "567";
                                MainActivity.this.END = "585";
                                break;
                            case 21:
                                MainActivity.this.START = "586";
                                MainActivity.this.END = "594";
                                break;
                            case 22:
                                MainActivity.this.START = "595";
                                MainActivity.this.END = "604";
                                break;
                            case 23:
                                MainActivity.this.START = "605";
                                MainActivity.this.END = "626";
                                break;
                            case 24:
                                MainActivity.this.START = "627";
                                MainActivity.this.END = "646";
                                break;
                            case 25:
                                MainActivity.this.START = "647";
                                MainActivity.this.END = "666";
                                break;
                            case 26:
                                MainActivity.this.START = "667";
                                MainActivity.this.END = "686";
                                break;
                            case 27:
                                MainActivity.this.START = "687";
                                MainActivity.this.END = "717";
                                break;
                            case 28:
                                MainActivity.this.START = "718";
                                MainActivity.this.END = "745";
                                break;
                        }
                        break;
                    case "14":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "84";
                                break;
                            case 1:
                                MainActivity.this.START = "85";
                                MainActivity.this.END = "111";
                                break;
                            case 2:
                                MainActivity.this.START = "112";
                                MainActivity.this.END = "281";
                                break;
                            case 3:
                                MainActivity.this.START = "282";
                                MainActivity.this.END = "321";
                                break;
                            case 4:
                                MainActivity.this.START = "322";
                                MainActivity.this.END = "375";
                                break;
                            case 5:
                                MainActivity.this.START = "376";
                                MainActivity.this.END = "445";
                                break;
                            case 6:
                                MainActivity.this.START = "446";
                                MainActivity.this.END = "473";
                                break;
                            case 7:
                                MainActivity.this.START = "474";
                                MainActivity.this.END = "531";
                                break;
                            case 8:
                                MainActivity.this.START = "532";
                                MainActivity.this.END = "562";
                                break;
                            case 9:
                                MainActivity.this.START = "563";
                                MainActivity.this.END = "606";
                                break;
                            case 10:
                                MainActivity.this.START = "607";
                                MainActivity.this.END = "630";
                                break;
                            case 11:
                                MainActivity.this.START = "631";
                                MainActivity.this.END = "650";
                                break;
                            case 12:
                                MainActivity.this.START = "651";
                                MainActivity.this.END = "719";
                                break;
                            case 13:
                                MainActivity.this.START = "720";
                                MainActivity.this.END = "764";
                                break;
                            case 14:
                                MainActivity.this.START = "765";
                                MainActivity.this.END = "809";
                                break;
                            case 15:
                                MainActivity.this.START = "810";
                                MainActivity.this.END = "829";
                                break;
                            case 16:
                                MainActivity.this.START = "830";
                                MainActivity.this.END = "1441";
                                break;
                        }
                        break;
                    case "17":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "100";
                                break;
                            case 1:
                                MainActivity.this.START = "101";
                                MainActivity.this.END = "130";
                                break;
                            case 2:
                                MainActivity.this.START = "131";
                                MainActivity.this.END = "158";
                                break;
                            case 3:
                                MainActivity.this.START = "159";
                                MainActivity.this.END = "186";
                                break;
                            case 4:
                                MainActivity.this.START = "187";
                                MainActivity.this.END = "220";
                                break;
                            case 5:
                                MainActivity.this.START = "221";
                                MainActivity.this.END = "282";
                                break;
                            case 6:
                                MainActivity.this.START = "283";
                                MainActivity.this.END = "338";
                                break;
                            case 7:
                                MainActivity.this.START = "339";
                                MainActivity.this.END = "393";
                                break;
                            case 8:
                                MainActivity.this.START = "394";
                                MainActivity.this.END = "410";
                                break;
                        }
                        break;
                    case "18":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "14";
                                break;
                            case 1:
                                MainActivity.this.START = "15";
                                MainActivity.this.END = "29";
                                break;
                            case 2:
                                MainActivity.this.START = "30";
                                MainActivity.this.END = "44";
                                break;
                            case 3:
                                MainActivity.this.START = "45";
                                MainActivity.this.END = "59";
                                break;
                            case 4:
                                MainActivity.this.START = "60";
                                MainActivity.this.END = "74";
                                break;
                            case 5:
                                MainActivity.this.START = "75";
                                MainActivity.this.END = "89";
                                break;
                            case 6:
                                MainActivity.this.START = "90";
                                MainActivity.this.END = "104";
                                break;
                            case 7:
                                MainActivity.this.START = "105";
                                MainActivity.this.END = "119";
                                break;
                            case 8:
                                MainActivity.this.START = "120";
                                MainActivity.this.END = "149";
                                break;
                            case 9:
                                MainActivity.this.START = "150";
                                MainActivity.this.END = "179";
                                break;
                            case 10:
                                MainActivity.this.START = "180";
                                MainActivity.this.END = "191";
                                break;
                            case 11:
                                MainActivity.this.START = "192";
                                MainActivity.this.END = "205";
                                break;
                            case 12:
                                MainActivity.this.START = "206";
                                MainActivity.this.END = "254";
                                break;
                            case 13:
                                MainActivity.this.START = "255";
                                MainActivity.this.END = "269";
                                break;
                            case 14:
                                MainActivity.this.START = "270";
                                MainActivity.this.END = "284";
                                break;
                            case 15:
                                MainActivity.this.START = "285";
                                MainActivity.this.END = "299";
                                break;
                            case 16:
                                MainActivity.this.START = "300";
                                MainActivity.this.END = "312";
                                break;
                            case 17:
                                MainActivity.this.START = "313";
                                MainActivity.this.END = "327";
                                break;
                            case 18:
                                MainActivity.this.START = "328";
                                MainActivity.this.END = "342";
                                break;
                            case 19:
                                MainActivity.this.START = "343";
                                MainActivity.this.END = "357";
                                break;
                            case 20:
                                MainActivity.this.START = "358";
                                MainActivity.this.END = "387";
                                break;
                            case 21:
                                MainActivity.this.START = "388";
                                MainActivity.this.END = "416";
                                break;
                            case 22:
                                MainActivity.this.START = "417";
                                MainActivity.this.END = "431";
                                break;
                            case 23:
                                MainActivity.this.START = "432";
                                MainActivity.this.END = "471";
                                break;
                            case 24:
                                MainActivity.this.START = "472";
                                MainActivity.this.END = "509";
                                break;
                            case 25:
                                MainActivity.this.START = "510";
                                MainActivity.this.END = "529";
                                break;
                            case 26:
                                MainActivity.this.START = "530";
                                MainActivity.this.END = "559";
                                break;
                            case 27:
                                MainActivity.this.START = "560";
                                MainActivity.this.END = "590";
                                break;
                            case 28:
                                MainActivity.this.START = "591";
                                MainActivity.this.END = "610";
                                break;
                            case 29:
                                MainActivity.this.START = "611";
                                MainActivity.this.END = "635";
                                break;
                            case 30:
                                MainActivity.this.START = "636";
                                MainActivity.this.END = "664";
                                break;
                            case 31:
                                MainActivity.this.START = "665";
                                MainActivity.this.END = "722";
                                break;
                            case 32:
                                MainActivity.this.START = "723";
                                MainActivity.this.END = "764";
                                break;
                            case 33:
                                MainActivity.this.START = "765";
                                MainActivity.this.END = "809";
                                break;
                            case 34:
                                MainActivity.this.START = "810";
                                MainActivity.this.END = "839";
                                break;
                            case 35:
                                MainActivity.this.START = "840";
                                MainActivity.this.END = "884";
                                break;
                            case 36:
                                MainActivity.this.START = "885";
                                MainActivity.this.END = "947";
                                break;
                            case 37:
                                MainActivity.this.START = "948";
                                MainActivity.this.END = "991";
                                break;
                        }
                        break;
                    case "19":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "25";
                                break;
                            case 1:
                                MainActivity.this.START = "26";
                                MainActivity.this.END = "63";
                                break;
                            case 2:
                                MainActivity.this.START = "64";
                                MainActivity.this.END = "132";
                                break;
                            case 3:
                                MainActivity.this.START = "133";
                                MainActivity.this.END = "197";
                                break;
                            case 4:
                                MainActivity.this.START = "198";
                                MainActivity.this.END = "216";
                                break;
                            case 5:
                                MainActivity.this.START = "217";
                                MainActivity.this.END = "250";
                                break;
                            case 6:
                                MainActivity.this.START = "251";
                                MainActivity.this.END = "267";
                                break;
                            case 7:
                                MainActivity.this.START = "268";
                                MainActivity.this.END = "287";
                                break;
                            case 8:
                                MainActivity.this.START = "288";
                                MainActivity.this.END = "348";
                                break;
                            case 9:
                                MainActivity.this.START = "349";
                                MainActivity.this.END = "380";
                                break;
                            case 10:
                                MainActivity.this.START = "381";
                                MainActivity.this.END = "411";
                                break;
                            case 11:
                                MainActivity.this.START = "412";
                                MainActivity.this.END = "456";
                                break;
                            case 12:
                                MainActivity.this.START = "457";
                                MainActivity.this.END = "518";
                                break;
                            case 13:
                                MainActivity.this.START = "519";
                                MainActivity.this.END = "636";
                                break;
                            case 14:
                                MainActivity.this.START = "637";
                                MainActivity.this.END = "697";
                                break;
                            case 15:
                                MainActivity.this.START = "698";
                                MainActivity.this.END = "822";
                                break;
                            case 16:
                                MainActivity.this.START = "823";
                                MainActivity.this.END = "884";
                                break;
                        }
                        break;
                    case "20":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "60";
                                break;
                            case 1:
                                MainActivity.this.START = "61";
                                MainActivity.this.END = "110";
                                break;
                            case 2:
                                MainActivity.this.START = "111";
                                MainActivity.this.END = "196";
                                break;
                            case 3:
                                MainActivity.this.START = "197";
                                MainActivity.this.END = "305";
                                break;
                            case 4:
                                MainActivity.this.START = "306";
                                MainActivity.this.END = "333";
                                break;
                            case 5:
                                MainActivity.this.START = "334";
                                MainActivity.this.END = "429";
                                break;
                            case 6:
                                MainActivity.this.START = "430";
                                MainActivity.this.END = "498";
                                break;
                            case 7:
                                MainActivity.this.START = "499";
                                MainActivity.this.END = "579";
                                break;
                            case 8:
                                MainActivity.this.START = "580";
                                MainActivity.this.END = "619";
                                break;
                            case 9:
                                MainActivity.this.START = "620";
                                MainActivity.this.END = "708";
                                break;
                            case 10:
                                MainActivity.this.START = "709";
                                MainActivity.this.END = "766";
                                break;
                            case 11:
                                MainActivity.this.START = "767";
                                MainActivity.this.END = "842";
                                break;
                            case 12:
                                MainActivity.this.START = "843";
                                MainActivity.this.END = "932";
                                break;
                        }
                        break;
                    case "21":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "233";
                                break;
                            case 1:
                                MainActivity.this.START = "234";
                                MainActivity.this.END = "321";
                                break;
                            case 2:
                                MainActivity.this.START = "322";
                                MainActivity.this.END = "736";
                                break;
                            case 3:
                                MainActivity.this.START = "737";
                                MainActivity.this.END = "1087";
                                break;
                            case 4:
                                MainActivity.this.START = "1088";
                                MainActivity.this.END = "1252";
                                break;
                            case 5:
                                MainActivity.this.START = "1253";
                                MainActivity.this.END = "1512";
                                break;
                            case 6:
                                MainActivity.this.START = "1513";
                                MainActivity.this.END = "1766";
                                break;
                            case 7:
                                MainActivity.this.START = "1767";
                                MainActivity.this.END = "2261";
                                break;
                            case 8:
                                MainActivity.this.START = "2262";
                                MainActivity.this.END = "2436";
                                break;
                            case 9:
                                MainActivity.this.START = "2436";
                                MainActivity.this.END = "2919";
                                break;
                            case 10:
                                MainActivity.this.START = "2920";
                                MainActivity.this.END = "3624";
                                break;
                            case 11:
                                MainActivity.this.START = "3625";
                                MainActivity.this.END = "4004";
                                break;
                            case 12:
                                MainActivity.this.START = "4005";
                                MainActivity.this.END = "4553";
                                break;
                            case 13:
                                MainActivity.this.START = "4554";
                                MainActivity.this.END = "5148";
                                break;
                            case 14:
                                MainActivity.this.START = "5149";
                                MainActivity.this.END = "5641";
                                break;
                            case 15:
                                MainActivity.this.START = "5642";
                                MainActivity.this.END = "6441";
                                break;
                            case 16:
                                MainActivity.this.START = "6442";
                                MainActivity.this.END = "6855";
                                break;
                            case 17:
                                MainActivity.this.START = "6856";
                                MainActivity.this.END = "7141";
                                break;
                            case 18:
                                MainActivity.this.START = "7142";
                                MainActivity.this.END = "7408";
                                break;
                            case 19:
                                MainActivity.this.START = "7409";
                                MainActivity.this.END = "7712";
                                break;
                            case 20:
                                MainActivity.this.START = "7713";
                                MainActivity.this.END = "7989";
                                break;
                            case 21:
                                MainActivity.this.START = "7990";
                                MainActivity.this.END = "8149";
                                break;
                            case 22:
                                MainActivity.this.START = "8150";
                                MainActivity.this.END = "8204";
                                break;
                            case 23:
                                MainActivity.this.START = "8205";
                                MainActivity.this.END = "8275";
                                break;
                            case 24:
                                MainActivity.this.START = "8276";
                                MainActivity.this.END = "8339";
                                break;
                            case 25:
                                MainActivity.this.START = "8340";
                                MainActivity.this.END = "8515";
                                break;
                            case 26:
                                MainActivity.this.START = "8516";
                                MainActivity.this.END = "8632";
                                break;
                            case 27:
                                MainActivity.this.START = "8633";
                                MainActivity.this.END = "8705";
                                break;
                            case 28:
                                MainActivity.this.START = "8706";
                                MainActivity.this.END = "8735";
                                break;
                            case 29:
                                MainActivity.this.START = "8736";
                                MainActivity.this.END = "8846";
                                break;
                            case 30:
                                MainActivity.this.START = "8847";
                                MainActivity.this.END = "8996";
                                break;
                            case 31:
                                MainActivity.this.START = "8997";
                                MainActivity.this.END = "9049";
                                break;
                            case 32:
                                MainActivity.this.START = "9050";
                                MainActivity.this.END = "9209";
                                break;
                            case 33:
                                MainActivity.this.START = "9210";
                                MainActivity.this.END = "9284";
                                break;
                            case 34:
                                MainActivity.this.START = "9285";
                                MainActivity.this.END = "9368";
                                break;
                            case 35:
                                MainActivity.this.START = "9369";
                                MainActivity.this.END = "9392";
                                break;
                            case 36:
                                MainActivity.this.START = "9393";
                                MainActivity.this.END = "9412";
                                break;
                            case 37:
                                MainActivity.this.START = "9413";
                                MainActivity.this.END = "9457";
                                break;
                            case 38:
                                MainActivity.this.START = "9458";
                                MainActivity.this.END = "9474";
                                break;
                        }
                        break;
                    case "22":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "48";
                                break;
                            case 1:
                                MainActivity.this.START = "49";
                                MainActivity.this.END = "108";
                                break;
                            case 2:
                                MainActivity.this.START = "109";
                                MainActivity.this.END = "148";
                                break;
                            case 3:
                                MainActivity.this.START = "149";
                                MainActivity.this.END = "168";
                                break;
                            case 4:
                                MainActivity.this.START = "169";
                                MainActivity.this.END = "208";
                                break;
                            case 5:
                                MainActivity.this.START = "209";
                                MainActivity.this.END = "238";
                                break;
                            case 6:
                                MainActivity.this.START = "239";
                                MainActivity.this.END = "288";
                                break;
                            case 7:
                                MainActivity.this.START = "289";
                                MainActivity.this.END = "348";
                                break;
                            case 8:
                                MainActivity.this.START = "349";
                                MainActivity.this.END = "398";
                                break;
                            case 9:
                                MainActivity.this.START = "399";
                                MainActivity.this.END = "437";
                                break;
                            case 10:
                                MainActivity.this.START = "438";
                                MainActivity.this.END = "527";
                                break;
                            case 11:
                                MainActivity.this.START = "528";
                                MainActivity.this.END = "557";
                                break;
                            case 12:
                                MainActivity.this.START = "558";
                                MainActivity.this.END = "637";
                                break;
                            case 13:
                                MainActivity.this.START = "638";
                                MainActivity.this.END = "687";
                                break;
                            case 14:
                                MainActivity.this.START = "688";
                                MainActivity.this.END = "717";
                                break;
                            case 15:
                                MainActivity.this.START = "718";
                                MainActivity.this.END = "757";
                                break;
                            case 16:
                                MainActivity.this.START = "758";
                                MainActivity.this.END = "797";
                                break;
                            case 17:
                                MainActivity.this.START = "798";
                                MainActivity.this.END = "846";
                                break;
                            case 18:
                                MainActivity.this.START = "847";
                                MainActivity.this.END = "886";
                                break;
                            case 19:
                                MainActivity.this.START = "887";
                                MainActivity.this.END = "930";
                                break;
                            case 20:
                                MainActivity.this.START = "931";
                                MainActivity.this.END = "996";
                                break;
                        }
                        break;
                    case "23":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "38";
                                break;
                            case 1:
                                MainActivity.this.START = "39";
                                MainActivity.this.END = "67";
                                break;
                            case 2:
                                MainActivity.this.START = "68";
                                MainActivity.this.END = "100";
                                break;
                            case 3:
                                MainActivity.this.START = "101";
                                MainActivity.this.END = "132";
                                break;
                            case 4:
                                MainActivity.this.START = "133";
                                MainActivity.this.END = "164";
                                break;
                            case 5:
                                MainActivity.this.START = "165";
                                MainActivity.this.END = "184";
                                break;
                            case 6:
                                MainActivity.this.START = "185";
                                MainActivity.this.END = "237";
                                break;
                            case 7:
                                MainActivity.this.START = "238";
                                MainActivity.this.END = "255";
                                break;
                            case 8:
                                MainActivity.this.START = "256";
                                MainActivity.this.END = "293";
                                break;
                            case 9:
                                MainActivity.this.START = "294";
                                MainActivity.this.END = "328";
                                break;
                            case 10:
                                MainActivity.this.START = "329";
                                MainActivity.this.END = "364";
                                break;
                            case 11:
                                MainActivity.this.START = "365";
                                MainActivity.this.END = "400";
                                break;
                            case 12:
                                MainActivity.this.START = "401";
                                MainActivity.this.END = "436";
                                break;
                            case 13:
                                MainActivity.this.START = "437";
                                MainActivity.this.END = "476";
                                break;
                            case 14:
                                MainActivity.this.START = "477";
                                MainActivity.this.END = "490";
                                break;
                            case 15:
                                MainActivity.this.START = "491";
                                MainActivity.this.END = "498";
                                break;
                        }
                        break;
                    case "24":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "50";
                                break;
                            case 1:
                                MainActivity.this.START = "51";
                                MainActivity.this.END = "100";
                                break;
                            case 2:
                                MainActivity.this.START = "101";
                                MainActivity.this.END = "150";
                                break;
                            case 3:
                                MainActivity.this.START = "151";
                                MainActivity.this.END = "200";
                                break;
                            case 4:
                                MainActivity.this.START = "201";
                                MainActivity.this.END = "250";
                                break;
                            case 5:
                                MainActivity.this.START = "251";
                                MainActivity.this.END = "300";
                                break;
                            case 6:
                                MainActivity.this.START = "301";
                                MainActivity.this.END = "350";
                                break;
                            case 7:
                                MainActivity.this.START = "351";
                                MainActivity.this.END = "400";
                                break;
                            case 8:
                                MainActivity.this.START = "401";
                                MainActivity.this.END = "451";
                                break;
                            case 9:
                                MainActivity.this.START = "452";
                                MainActivity.this.END = "500";
                                break;
                            case 10:
                                MainActivity.this.START = "501";
                                MainActivity.this.END = "550";
                                break;
                            case 11:
                                MainActivity.this.START = "551";
                                MainActivity.this.END = "600";
                                break;
                            case 12:
                                MainActivity.this.START = "601";
                                MainActivity.this.END = "650";
                                break;
                            case 13:
                                MainActivity.this.START = "651";
                                MainActivity.this.END = "700";
                                break;
                            case 14:
                                MainActivity.this.START = "701";
                                MainActivity.this.END = "750";
                                break;
                            case 15:
                                MainActivity.this.START = "751";
                                MainActivity.this.END = "800";
                                break;
                            case 16:
                                MainActivity.this.START = "801";
                                MainActivity.this.END = "850";
                                break;
                            case 17:
                                MainActivity.this.START = "851";
                                MainActivity.this.END = "900";
                                break;
                            case 18:
                                MainActivity.this.START = "901";
                                MainActivity.this.END = "941";
                                break;
                            case 19:
                                MainActivity.this.START = "942";
                                MainActivity.this.END = "991";
                                break;
                            case 20:
                                MainActivity.this.START = "992";
                                MainActivity.this.END = "1041";
                                break;
                            case 21:
                                MainActivity.this.START = "1042";
                                MainActivity.this.END = "1091";
                                break;
                            case 22:
                                MainActivity.this.START = "1092";
                                MainActivity.this.END = "1141";
                                break;
                            case 23:
                                MainActivity.this.START = "1142";
                                MainActivity.this.END = "1191";
                                break;
                            case 24:
                                MainActivity.this.START = "1192";
                                MainActivity.this.END = "1214";
                                break;
                            case 25:
                                MainActivity.this.START = "1215";
                                MainActivity.this.END = "1254";
                                break;
                            case 26:
                                MainActivity.this.START = "1255";
                                MainActivity.this.END = "1294";
                                break;
                            case 27:
                                MainActivity.this.START = "1295";
                                MainActivity.this.END = "1334";
                                break;
                            case 28:
                                MainActivity.this.START = "1335";
                                MainActivity.this.END = "1374";
                                break;
                            case 29:
                                MainActivity.this.START = "1375";
                                MainActivity.this.END = "1415";
                                break;
                            case 30:
                                MainActivity.this.START = "1416";
                                MainActivity.this.END = "1433";
                                break;
                            case 31:
                                MainActivity.this.START = "1434";
                                MainActivity.this.END = "1493";
                                break;
                            case 32:
                                MainActivity.this.START = "1494";
                                MainActivity.this.END = "1553";
                                break;
                            case 33:
                                MainActivity.this.START = "1554";
                                MainActivity.this.END = "1613";
                                break;
                            case 34:
                                MainActivity.this.START = "1614";
                                MainActivity.this.END = "1673";
                                break;
                            case 35:
                                MainActivity.this.START = "1674";
                                MainActivity.this.END = "1733";
                                break;
                            case 36:
                                MainActivity.this.START = "1734";
                                MainActivity.this.END = "1793";
                                break;
                            case 37:
                                MainActivity.this.START = "1794";
                                MainActivity.this.END = "1853";
                                break;
                            case 38:
                                MainActivity.this.START = "1854";
                                MainActivity.this.END = "1913";
                                break;
                            case 39:
                                MainActivity.this.START = "1914";
                                MainActivity.this.END = "1952";
                                break;
                        }
                        break;
                    case "304":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "500";
                                break;
                            case 1:
                                MainActivity.this.START = "501";
                                MainActivity.this.END = "1500";
                                break;
                            case 2:
                                MainActivity.this.START = "1501";
                                MainActivity.this.END = "2500";
                                break;
                            case 3:
                                MainActivity.this.START = "2501";
                                MainActivity.this.END = "3500";
                                break;
                            case 4:
                                MainActivity.this.START = "3501";
                                MainActivity.this.END = "4500";
                                break;
                            case 5:
                                MainActivity.this.START = "4501";
                                MainActivity.this.END = "5500";
                                break;
                            case 6:
                                MainActivity.this.START = "5501";
                                MainActivity.this.END = "6500";
                                break;
                            case 7:
                                MainActivity.this.START = "6501";
                                MainActivity.this.END = "7500";
                                break;
                            case 8:
                                MainActivity.this.START = "7501";
                                MainActivity.this.END = "8500";
                                break;
                            case 9:
                                MainActivity.this.START = "8501";
                                MainActivity.this.END = "9500";
                                break;
                            case 10:
                                MainActivity.this.START = "9501";
                                MainActivity.this.END = "10500";
                                break;
                            case 11:
                                MainActivity.this.START = "10501";
                                MainActivity.this.END = "11155";
                                break;
                        }
                        break;
                    case "305":
                        int iIndexOf = Arrays.asList(MainActivity.this.topics).indexOf(strTrim);
                        if (iIndexOf == 0) {
                            MainActivity.this.START = "1";
                            MainActivity.this.END = "734";
                        } else if (iIndexOf == 1) {
                            MainActivity.this.START = "735";
                            MainActivity.this.END = "1259";
                        } else if (iIndexOf == 2) {
                            MainActivity.this.START = "1260";
                            MainActivity.this.END = "1810";
                        } else if (iIndexOf == 3) {
                            MainActivity.this.START = "1811";
                            MainActivity.this.END = "2242";
                        } else if (iIndexOf == 4) {
                            MainActivity.this.START = "2243";
                            MainActivity.this.END = "2641";
                        } else if (iIndexOf == 5) {
                            MainActivity.this.START = "2642";
                            MainActivity.this.END = "2666";
                        }
                        break;
                    case "306":
                        int iIndexOf2 = Arrays.asList(MainActivity.this.topics).indexOf(strTrim);
                        if (iIndexOf2 == 0) {
                            MainActivity.this.START = "1";
                            MainActivity.this.END = "659";
                        } else if (iIndexOf2 == 1) {
                            MainActivity.this.START = "660";
                            MainActivity.this.END = "1280";
                        } else if (iIndexOf2 == 2) {
                            MainActivity.this.START = "1281";
                            MainActivity.this.END = "1419";
                        }
                        break;
                    case "307":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "50";
                                break;
                            case 1:
                                MainActivity.this.START = "51";
                                MainActivity.this.END = "99";
                                break;
                            case 2:
                                MainActivity.this.START = "100";
                                MainActivity.this.END = "148";
                                break;
                            case 3:
                                MainActivity.this.START = "149";
                                MainActivity.this.END = "198";
                                break;
                            case 4:
                                MainActivity.this.START = "199";
                                MainActivity.this.END = "248";
                                break;
                            case 5:
                                MainActivity.this.START = "249";
                                MainActivity.this.END = "298";
                                break;
                            case 6:
                                MainActivity.this.START = "299";
                                MainActivity.this.END = "348";
                                break;
                            case 7:
                                MainActivity.this.START = "349";
                                MainActivity.this.END = "398";
                                break;
                            case 8:
                                MainActivity.this.START = "399";
                                MainActivity.this.END = "448";
                                break;
                            case 9:
                                MainActivity.this.START = "449";
                                MainActivity.this.END = "498";
                                break;
                            case 10:
                                MainActivity.this.START = "499";
                                MainActivity.this.END = "543";
                                break;
                            case 11:
                                MainActivity.this.START = "544";
                                MainActivity.this.END = "593";
                                break;
                            case 12:
                                MainActivity.this.START = "594";
                                MainActivity.this.END = "643";
                                break;
                            case 13:
                                MainActivity.this.START = "644";
                                MainActivity.this.END = "693";
                                break;
                            case 14:
                                MainActivity.this.START = "694";
                                MainActivity.this.END = "743";
                                break;
                            case 15:
                                MainActivity.this.START = "744";
                                MainActivity.this.END = "793";
                                break;
                            case 16:
                                MainActivity.this.START = "794";
                                MainActivity.this.END = "843";
                                break;
                            case 17:
                                MainActivity.this.START = "844";
                                MainActivity.this.END = "893";
                                break;
                            case 18:
                                MainActivity.this.START = "894";
                                MainActivity.this.END = "952";
                                break;
                            case 19:
                                MainActivity.this.START = "953";
                                MainActivity.this.END = "1002";
                                break;
                            case 20:
                                MainActivity.this.START = "1003";
                                MainActivity.this.END = "1052";
                                break;
                            case 21:
                                MainActivity.this.START = "1053";
                                MainActivity.this.END = "1102";
                                break;
                            case 22:
                                MainActivity.this.START = "1103";
                                MainActivity.this.END = "1152";
                                break;
                            case 23:
                                MainActivity.this.START = "1153";
                                MainActivity.this.END = "1202";
                                break;
                            case 24:
                                MainActivity.this.START = "1203";
                                MainActivity.this.END = "1252";
                                break;
                            case 25:
                                MainActivity.this.START = "1253";
                                MainActivity.this.END = "1302";
                                break;
                            case 26:
                                MainActivity.this.START = "1303";
                                MainActivity.this.END = "1350";
                                break;
                            case 27:
                                MainActivity.this.START = "1351";
                                MainActivity.this.END = "1414";
                                break;
                            case 28:
                                MainActivity.this.START = "1415";
                                MainActivity.this.END = "1462";
                                break;
                            case 29:
                                MainActivity.this.START = "1463";
                                MainActivity.this.END = "1512";
                                break;
                            case 30:
                                MainActivity.this.START = "1513";
                                MainActivity.this.END = "1562";
                                break;
                            case 31:
                                MainActivity.this.START = "1563";
                                MainActivity.this.END = "1632";
                                break;
                            case 32:
                                MainActivity.this.START = "1633";
                                MainActivity.this.END = "1693";
                                break;
                            case 33:
                                MainActivity.this.START = "1694";
                                MainActivity.this.END = "1757";
                                break;
                            case 34:
                                MainActivity.this.START = "1758";
                                MainActivity.this.END = "1807";
                                break;
                            case 35:
                                MainActivity.this.START = "1808";
                                MainActivity.this.END = "1857";
                                break;
                            case 36:
                                MainActivity.this.START = "1858";
                                MainActivity.this.END = "1907";
                                break;
                            case 37:
                                MainActivity.this.START = "1908";
                                MainActivity.this.END = "1957";
                                break;
                            case 38:
                                MainActivity.this.START = "1958";
                                MainActivity.this.END = "2007";
                                break;
                            case 39:
                                MainActivity.this.START = "2008";
                                MainActivity.this.END = "2057";
                                break;
                            case 40:
                                MainActivity.this.START = "2058";
                                MainActivity.this.END = "2107";
                                break;
                            case 41:
                                MainActivity.this.START = "2108";
                                MainActivity.this.END = "2157";
                                break;
                            case 42:
                                MainActivity.this.START = "2158";
                                MainActivity.this.END = "2207";
                                break;
                            case 43:
                                MainActivity.this.START = "2208";
                                MainActivity.this.END = "2257";
                                break;
                            case 44:
                                MainActivity.this.START = "2258";
                                MainActivity.this.END = "2307";
                                break;
                            case 45:
                                MainActivity.this.START = "2308";
                                MainActivity.this.END = "2357";
                                break;
                            case 46:
                                MainActivity.this.START = "2358";
                                MainActivity.this.END = "2407";
                                break;
                            case 47:
                                MainActivity.this.START = "2408";
                                MainActivity.this.END = "2457";
                                break;
                            case 48:
                                MainActivity.this.START = "2458";
                                MainActivity.this.END = "2527";
                                break;
                        }
                        break;
                    case "308":
                        int iIndexOf3 = Arrays.asList(MainActivity.this.topics).indexOf(strTrim);
                        if (iIndexOf3 == 0) {
                            MainActivity.this.START = "1";
                            MainActivity.this.END = "500";
                        } else if (iIndexOf3 == 1) {
                            MainActivity.this.START = "501";
                            MainActivity.this.END = "1000";
                        } else if (iIndexOf3 == 2) {
                            MainActivity.this.START = "1001";
                            MainActivity.this.END = "1500";
                        } else if (iIndexOf3 == 3) {
                            MainActivity.this.START = "1501";
                            MainActivity.this.END = "2006";
                        }
                        break;
                    case "309":
                        switch (Arrays.asList(MainActivity.this.topics).indexOf(strTrim)) {
                            case 0:
                                MainActivity.this.START = "1";
                                MainActivity.this.END = "50";
                                break;
                            case 1:
                                MainActivity.this.START = "51";
                                MainActivity.this.END = "145";
                                break;
                            case 2:
                                MainActivity.this.START = "146";
                                MainActivity.this.END = "303";
                                break;
                            case 3:
                                MainActivity.this.START = "304";
                                MainActivity.this.END = "459";
                                break;
                            case 4:
                                MainActivity.this.START = "460";
                                MainActivity.this.END = "509";
                                break;
                            case 5:
                                MainActivity.this.START = "510";
                                MainActivity.this.END = "1635";
                                break;
                            case 6:
                                MainActivity.this.START = "1636";
                                MainActivity.this.END = "1970";
                                break;
                            case 7:
                                MainActivity.this.START = "1971";
                                MainActivity.this.END = "2616";
                                break;
                            case 8:
                                MainActivity.this.START = "2617";
                                MainActivity.this.END = "2929";
                                break;
                            case 9:
                                MainActivity.this.START = "2930";
                                MainActivity.this.END = "3042";
                                break;
                            case 10:
                                MainActivity.this.START = "3043";
                                MainActivity.this.END = "3803";
                                break;
                            case 11:
                                MainActivity.this.START = "3804";
                                MainActivity.this.END = "3900";
                                break;
                            case 12:
                                MainActivity.this.START = "3901";
                                MainActivity.this.END = "4884";
                                break;
                            case 13:
                                MainActivity.this.START = "4885";
                                MainActivity.this.END = "4980";
                                break;
                            case 14:
                                MainActivity.this.START = "4981";
                                MainActivity.this.END = "4998";
                                break;
                            case 15:
                                MainActivity.this.START = "4999";
                                MainActivity.this.END = "5028";
                                break;
                            case 16:
                                MainActivity.this.START = "5029";
                                MainActivity.this.END = "5128";
                                break;
                            case 17:
                                MainActivity.this.START = "5129";
                                MainActivity.this.END = "5376";
                                break;
                            case 18:
                                MainActivity.this.START = "5377";
                                MainActivity.this.END = "5717";
                                break;
                            case 19:
                                MainActivity.this.START = "5718";
                                MainActivity.this.END = "6269";
                                break;
                            case 20:
                                MainActivity.this.START = "6270";
                                MainActivity.this.END = "7683";
                                break;
                            case 21:
                                MainActivity.this.START = "7684";
                                MainActivity.this.END = "8099";
                                break;
                            case 22:
                                MainActivity.this.START = "8100";
                                MainActivity.this.END = "8699";
                                break;
                            case 23:
                                MainActivity.this.START = "8700";
                                MainActivity.this.END = "9037";
                                break;
                            case 24:
                                MainActivity.this.START = "9038";
                                MainActivity.this.END = "9359";
                                break;
                            case 25:
                                MainActivity.this.START = "9360";
                                MainActivity.this.END = "9802";
                                break;
                            case 26:
                                MainActivity.this.START = "9803";
                                MainActivity.this.END = "10009";
                                break;
                            case 27:
                                MainActivity.this.START = "10010";
                                MainActivity.this.END = "10168";
                                break;
                            case 28:
                                MainActivity.this.START = "10169";
                                MainActivity.this.END = "10267";
                                break;
                            case 29:
                                MainActivity.this.START = "10268";
                                MainActivity.this.END = "10405";
                                break;
                            case 30:
                                MainActivity.this.START = "10406";
                                MainActivity.this.END = "10459";
                                break;
                            case 31:
                                MainActivity.this.START = "10460";
                                MainActivity.this.END = "10892";
                                break;
                            case 32:
                                MainActivity.this.START = "10893";
                                MainActivity.this.END = "10992";
                                break;
                            case 33:
                                MainActivity.this.START = "10993";
                                MainActivity.this.END = "11428";
                                break;
                            case 34:
                                MainActivity.this.START = "11429";
                                MainActivity.this.END = "11748";
                                break;
                            case 35:
                                MainActivity.this.START = "11749";
                                MainActivity.this.END = "12331";
                                break;
                            case 36:
                                MainActivity.this.START = "12332";
                                MainActivity.this.END = "13058";
                                break;
                            case 37:
                                MainActivity.this.START = "13059";
                                MainActivity.this.END = "13147";
                                break;
                            case 38:
                                MainActivity.this.START = "13148";
                                MainActivity.this.END = "13186";
                                break;
                            case 39:
                                MainActivity.this.START = "13187";
                                MainActivity.this.END = "13304";
                                break;
                            case 40:
                                MainActivity.this.START = "13305";
                                MainActivity.this.END = "13363";
                                break;
                            case 41:
                                MainActivity.this.START = "13364";
                                MainActivity.this.END = "13404";
                                break;
                            case 42:
                                MainActivity.this.START = "13405";
                                MainActivity.this.END = "13420";
                                break;
                            case 43:
                                MainActivity.this.START = "13421";
                                MainActivity.this.END = "13514";
                                break;
                            case 44:
                                MainActivity.this.START = "13515";
                                MainActivity.this.END = "14173";
                                break;
                            case 45:
                                MainActivity.this.START = "14174";
                                MainActivity.this.END = "14775";
                                break;
                            case 46:
                                MainActivity.this.START = "14776";
                                MainActivity.this.END = "14875";
                                break;
                            case 47:
                                MainActivity.this.START = "14876";
                                MainActivity.this.END = "15465";
                                break;
                            case 48:
                                MainActivity.this.START = "15466";
                                MainActivity.this.END = "15773";
                                break;
                            case 49:
                                MainActivity.this.START = "15774";
                                MainActivity.this.END = "15872";
                                break;
                            case 50:
                                MainActivity.this.START = "15873";
                                MainActivity.this.END = "15920";
                                break;
                            case 51:
                                MainActivity.this.START = "15921";
                                MainActivity.this.END = "16362";
                                break;
                            case 52:
                                MainActivity.this.START = "16363";
                                MainActivity.this.END = "17318";
                                break;
                            case 53:
                                MainActivity.this.START = "17319";
                                MainActivity.this.END = "17684";
                                break;
                            case 54:
                                MainActivity.this.START = "17685";
                                MainActivity.this.END = "18030";
                                break;
                            case 55:
                                MainActivity.this.START = "18031";
                                MainActivity.this.END = "18472";
                                break;
                            case 56:
                                MainActivity.this.START = "18473";
                                MainActivity.this.END = "18535";
                                break;
                            case 57:
                                MainActivity.this.START = "18536";
                                MainActivity.this.END = "18712";
                                break;
                            case 58:
                                MainActivity.this.START = "18713";
                                MainActivity.this.END = "19058";
                                break;
                            case 59:
                                MainActivity.this.START = "19059";
                                MainActivity.this.END = "19353";
                                break;
                        }
                        break;
                }
            }
        });
    }
}
