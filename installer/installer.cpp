#include <windows.h>
#include <shellapi.h>
#include <urlmon.h>
#include <string>

static const wchar_t* PACK_URL =
    L"https://github.com/RockyRoadGames/Secret-Facility/releases/download/v1.0.1/Secret-Facility-1.0.1.mrpack";

int WINAPI wWinMain(HINSTANCE, HINSTANCE, PWSTR, int) {
    wchar_t userProfile[MAX_PATH] = {};
    DWORD n = GetEnvironmentVariableW(L"USERPROFILE", userProfile, MAX_PATH);

    if (n == 0 || n >= MAX_PATH) {
        MessageBoxW(nullptr, L"Could not find your Windows user profile.",
                    L"Secret Facility Installer", MB_OK | MB_ICONERROR);
        return 1;
    }

    std::wstring downloads = std::wstring(userProfile) + L"\\Downloads";
    std::wstring dir = downloads + L"\\Secret Facility";

    CreateDirectoryW(downloads.c_str(), nullptr);
    CreateDirectoryW(dir.c_str(), nullptr);

    std::wstring packPath = dir + L"\\Secret-Facility-1.0.1.mrpack";

    DeleteFileW(packPath.c_str());

    HRESULT hr = URLDownloadToFileW(nullptr, PACK_URL, packPath.c_str(), 0, nullptr);

    if (FAILED(hr)) {
        MessageBoxW(
            nullptr,
            L"Could not download the Secret Facility 1.0.1 modpack.\n\n"
            L"Check your internet connection and try the installer again.",
            L"Secret Facility Installer", MB_OK | MB_ICONERROR);
        return 2;
    }

    HINSTANCE result = ShellExecuteW(
        nullptr, L"open", packPath.c_str(), nullptr, nullptr, SW_SHOWNORMAL);

    if ((INT_PTR)result <= 32) {
        MessageBoxW(
            nullptr,
            L"The modpack downloaded successfully, but Windows could not open it automatically.\n\n"
            L"Open Downloads\\Secret Facility\\Secret-Facility-1.0.1.mrpack with Modrinth App.",
            L"Secret Facility Installer", MB_OK | MB_ICONINFORMATION);
        return 0;
    }

    MessageBoxW(
        nullptr,
        L"Secret Facility 1.0.1 has been downloaded to Downloads\\Secret Facility.\n\n"
        L"The .mrpack was opened for Modrinth App import.",
        L"Secret Facility Installer", MB_OK | MB_ICONINFORMATION);

    return 0;
}
