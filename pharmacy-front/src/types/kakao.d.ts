type PostcodeData = {
  address: string
}

type PostcodeOptions = {
  oncomplete: (data: PostcodeData) => void
}

declare const kakao: {
  Postcode: new (options: PostcodeOptions) => { open: () => void }
}
