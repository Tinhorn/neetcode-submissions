class Solution:
    def encode(self, strs: list[str]) -> str:
        return "".join(f"#{len(s)}#{s}" for s in strs)

    def decode(self, s: str) -> list[str]:
        result = []
        i = 0
        while i < len(s):
            length_end = s.find("#", i + 1)
            if length_end == -1:
                raise ValueError(s)
            str_length = int(s[i + 1:length_end])
            str_start = length_end + 1
            result.append(s[str_start:str_start + str_length])
            i = str_start + str_length
        return result